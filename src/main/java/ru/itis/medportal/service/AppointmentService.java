package ru.itis.medportal.service;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.medportal.dto.request.AppointmentRequest;
import ru.itis.medportal.dto.response.AppointmentResponse;
import ru.itis.medportal.mapper.AppointmentMapper;
import ru.itis.medportal.model.Appointment;
import ru.itis.medportal.model.Doctor;
import ru.itis.medportal.model.Patient;
import ru.itis.medportal.exception.AppointmentNotFoundException;
import ru.itis.medportal.repository.AppointmentRepository;
import ru.itis.medportal.exception.ValidationException;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientService patientService;
    private final DoctorService doctorService;
    private final AppointmentMapper appointmentMapper;
    private final MailjetEmailService mailjetEmailService;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              DoctorService doctorService,
                              PatientService patientService,
                              AppointmentMapper appointmentMapper,
                              MailjetEmailService mailjetEmailService) {
        this.appointmentRepository = appointmentRepository;
        this.doctorService = doctorService;
        this.patientService = patientService;
        this.appointmentMapper = appointmentMapper;
        this.mailjetEmailService = mailjetEmailService;
    }


    public Appointment findById(Long id) {
        return appointmentRepository.findById(id).orElseThrow(() -> new AppointmentNotFoundException("Приём не найден"));
    }

    @Cacheable(value = "appointments", key = "'patient:' + #patientId")
    public List<AppointmentResponse> findByPatientId(Long patientId) {
        return appointmentMapper.toAppointmentResponseList(appointmentRepository.findByPatientId(patientId));
    }

    @Cacheable(value = "appointments", key = "'doctor:' + #doctorId")
    public List<AppointmentResponse> findByDoctorId(Long doctorId) {
        return appointmentMapper.toAppointmentResponseList(appointmentRepository.findByDoctorId(doctorId));
    }

    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "appointments",key = "'doctor:'+#result.doctor.id"),
            @CacheEvict(value = "appointments",key = "'patient:'+#result.patient.id"),
    }
    )
    public AppointmentResponse create(AppointmentRequest request, Long patientId) {
        Doctor doctor = doctorService.findById(request.getDoctorId());
        Patient patient = patientService.findById(patientId);

        if (isTimeSlotBusy(request.getDoctorId(), request.getScheduledTime())) {
            throw new ValidationException("Выбранное время уже занято");
        }

        Appointment appointment = appointmentMapper.toAppointment(request);
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setPriceAtBooking(doctor.getPricePerVisitRub());
        appointment.setStatus(Appointment.AppointmentStatus.PENDING);

        Appointment saved = appointmentRepository.save(appointment);

        sendEmailToPatient(patient, doctor, saved, request.getComplaints());
        sendEmailToDoctor(patient, doctor, saved, request.getComplaints());
        return appointmentMapper.toAppointmentResponse(saved);
    }

    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "appointments",key = "'doctor:'+#result.doctor.id"),
            @CacheEvict(value = "appointments",key = "'patient:'+#result.patient.id"),
    }
    )
    public AppointmentResponse cancelAppointment(Long id) {
        Appointment appointment = findById(id);

        if (appointment.getScheduledTime().isBefore(LocalDateTime.now())) {
            throw new ValidationException("Нельзя отменить прошедшую запись");
        }

        appointment.setStatus(Appointment.AppointmentStatus.CANCELLED);

        return appointmentMapper.toAppointmentResponse(appointmentRepository.save(appointment));
    }

    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "appointments",key = "'doctor:'+#result.doctor.id"),
            @CacheEvict(value = "appointments",key = "'patient:'+#result.patient.id"),
    }
    )
    public AppointmentResponse confirmAppointment(Long id) {
        Appointment appointment = findById(id);

        if (appointment.getStatus() != Appointment.AppointmentStatus.PENDING) {
            throw new ValidationException("Можно подтвердить только ожидающую запись");
        }

        appointment.setStatus(Appointment.AppointmentStatus.CONFIRMED);
        return appointmentMapper.toAppointmentResponse(appointmentRepository.save(appointment));
    }


    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "appointments",key = "'doctor:'+#result.doctor.id"),
            @CacheEvict(value = "appointments",key = "'patient:'+#result.patient.id"),
    }
    )
    public AppointmentResponse completeAppointment(Long id, AppointmentRequest appointmentRequest) {
        Appointment appointment = findById(id);

        if (appointment.getStatus() != Appointment.AppointmentStatus.CONFIRMED &&
            appointment.getStatus() != Appointment.AppointmentStatus.IN_PROGRESS) {
            throw new ValidationException("Можно завершить только подтверждённую запись");
        }

        appointment.setStatus(Appointment.AppointmentStatus.COMPLETED);
        appointment.setRecommendation(appointmentRequest.getRecomendation());
        if (appointmentRequest.getDocumentPath() != null) {
            appointment.setDocumentPath(appointmentRequest.getDocumentPath());
        }
        return appointmentMapper.toAppointmentResponse(appointmentRepository.save(appointment));
    }

    private boolean isTimeSlotBusy(Long doctorId, LocalDateTime scheduledTime) {
        return appointmentRepository.isTimeSlotBusy(
            doctorId,
            scheduledTime,
            Appointment.AppointmentStatus.CANCELLED
        );
    }

    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "appointments",key = "'doctor:'+#result.doctor.id"),
            @CacheEvict(value = "appointments",key = "'patient:'+#result.patient.id"),
    }
    )
    public AppointmentResponse startAppointment(Long id) {
        Appointment appointment = findById(id);

        if (appointment.getStatus() != Appointment.AppointmentStatus.CONFIRMED) {
            throw new ValidationException("Можно начать только подтверждённую запись");
        }

        appointment.setStatus(Appointment.AppointmentStatus.IN_PROGRESS);
        return appointmentMapper.toAppointmentResponse(appointmentRepository.save(appointment));
    }

    private void sendEmailToPatient(Patient patient, Doctor doctor, Appointment appointment, String complaints) {
        String formattedDateTime = appointment.getScheduledTime().toString().replace("T", " ");
        String specialization = doctor.getSpecializations() != null && !doctor.getSpecializations().isEmpty()
                ? doctor.getSpecializations().get(0).getName()
                : "Не указана";

        String html = String.format("""
        <h2>Уважаемый(ая) %s %s!</h2>
        <p>Ваша запись к врачу <strong>%s %s</strong> успешно создана.</p>
        <p><strong>Дата и время:</strong> %s</p>
        <p><strong>Специализация:</strong> %s</p>
        <p><strong>Жалобы:</strong> %s</p>
        <p><strong>Статус:</strong> Ожидает подтверждения</p>
        <hr>
        <small>МедПортал - забота о вашем здоровье</small>
        """,
                patient.getName() != null ? patient.getName() : "",
                patient.getSurname() != null ? patient.getSurname() : "",
                doctor.getName() != null ? doctor.getName() : "",
                doctor.getSurname() != null ? doctor.getSurname() : "",
                formattedDateTime,
                specialization,
                complaints != null ? complaints : "Не указаны"
        );

        mailjetEmailService.sendEmail(
                patient.getEmail(),
                "Подтверждение записи на приём",
                html
        );
    }

    private void sendEmailToDoctor(Patient patient, Doctor doctor, Appointment appointment, String complaints) {
        String formattedDateTime = appointment.getScheduledTime().toString().replace("T", " ");

        String html = String.format("""
        <h2>Новая запись на приём!</h2>
        <p><strong>Пациент:</strong> %s %s</p>
        <p><strong>Email пациента:</strong> %s</p>
        <p><strong>Телефон:</strong> %s</p>
        <p><strong>Дата и время:</strong> %s</p>
        <p><strong>Жалобы:</strong> %s</p>
        <hr>
        <p><strong>ID записи:</strong> %d</p>
        <small>МедПортал - новая запись ожидает вашего подтверждения</small>
        """,
                patient.getName() != null ? patient.getName() : "",
                patient.getSurname() != null ? patient.getSurname() : "",
                patient.getEmail(),
                patient.getPhone() != null ? patient.getPhone() : "Не указан",
                formattedDateTime,
                complaints != null ? complaints : "Не указаны",
                appointment.getId()
        );

        mailjetEmailService.sendEmail(
                doctor.getEmail(),
                "Новая запись на приём",
                html
        );
    }

}
