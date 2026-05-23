package ru.itis.medportal.service;


import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.medportal.dto.request.DoctorUpdateRequest;
import ru.itis.medportal.dto.request.WorkingHourRequest;
import ru.itis.medportal.dto.response.DoctorResponse;
import ru.itis.medportal.dto.response.WorkingHourResponse;
import ru.itis.medportal.mapper.DoctorMapper;
import ru.itis.medportal.mapper.WorkingHoutMapper;
import ru.itis.medportal.model.*;
import ru.itis.medportal.exception.DoctorNotFoundException;
import ru.itis.medportal.exception.ValidationException;
import ru.itis.medportal.exception.WorkingHourNotFoundException;
import ru.itis.medportal.repository.AppointmentRepository;
import ru.itis.medportal.repository.DoctorRepository;
import ru.itis.medportal.repository.WorkingHourRepository;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@Service
@Transactional(readOnly = true)
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final WorkingHourRepository workingHourRepository;
    private final AppointmentRepository appointmentRepository;
    private final DoctorMapper doctorMapper;
    private final SpecializationService specializationService;
    private final WorkingHoutMapper workingHoutMapper;

    public DoctorService(DoctorRepository doctorRepository,
                         WorkingHourRepository workingHourRepository,
                         AppointmentRepository appointmentRepository,
                         DoctorMapper doctorMapper,
                         WorkingHoutMapper workingHoutMapper,
                         SpecializationService specializationService) {
        this.doctorRepository = doctorRepository;
        this.workingHourRepository = workingHourRepository;
        this.doctorMapper = doctorMapper;
        this.workingHoutMapper = workingHoutMapper;
        this.appointmentRepository = appointmentRepository;
        this.specializationService = specializationService;
    }

    public Doctor findById(Long id) {
        return doctorRepository.findById(id).orElseThrow(() -> new DoctorNotFoundException("Врач не найден"));
    }

    public Doctor findByIdWithSpecializations(Long id) {
        return doctorRepository.findByIdWithSpecializations(id).orElseThrow(() -> new DoctorNotFoundException("Врач не найден"));
    }

    @Cacheable(value = "doctors",key = "#id")
    public DoctorResponse findDoctorById(Long id) {
        return doctorMapper.toDoctorResponse(findByIdWithSpecializations(id));
    }

    @Cacheable(value = "doctors", key = "'all'")
    public List<DoctorResponse> findAll() {
        return doctorMapper.toDoctorResponseList(doctorRepository.findAll());
    }

    public List<DoctorResponse> findBySpecializationId(Long specId) {
        return doctorMapper.toDoctorResponseList(doctorRepository.findBySpecializationId(specId));
    }

    public List<DoctorResponse> findOnlineDoctors() {
        return doctorMapper.toDoctorResponseList(doctorRepository.findOnlineDoctors());
    }

    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "doctors",key = "'all'")
    },
    put = {
            @CachePut(value = "doctors", key = "#result.id")

    })
    public DoctorResponse save(Doctor doctor) {
        doctor.setRole(User.Role.ROLE_DOCTOR);
        doctor.setCreatedAt(LocalDateTime.now());
        return doctorMapper.toDoctorResponse(doctorRepository.save(doctor));
    }

    @Transactional
    @Caching(evict = {
            @CacheEvict(value = "doctors",key = "'all'")
    },
    put = {
            @CachePut(value = "doctors", key = "#result.id")

    })
    public DoctorResponse update(Long doctorId, DoctorUpdateRequest doctorDetails) {
        Doctor doctor = findById(doctorId);

        doctor.setName(doctorDetails.getName());
        doctor.setSurname(doctorDetails.getSurname());
        doctor.setAboutMe(doctorDetails.getAboutMe());
        doctor.setOnlineConsultations(doctorDetails.getOnlineConsultations());
        doctor.setPricePerVisitRub(doctorDetails.getPricePerVisitRub());
        doctor.setExperienceYears(doctorDetails.getExperienceYears());

        List<Specialization> specs = doctorDetails.getSpecializationIds().stream()
                .map(id -> specializationService.findById(id))
                .collect(Collectors.toList());
        doctor.setSpecializations(specs);


        return doctorMapper.toDoctorResponse(doctor);
    }

    public List<DoctorResponse> findDoctorsWithPriceBelowAverage() {
        return doctorMapper.toDoctorResponseList(doctorRepository.findDoctorsWithPriceBelowAverage());
    }

    public boolean existsByEmail(String email) {
        return doctorRepository.existsByEmail(email);
    }


    @Transactional
    @CacheEvict(value = "working-hours",key = "#doctorId")
    public void addWorkingHour(Long doctorId, WorkingHourRequest workingHourRequest) {
        Doctor doctor = doctorRepository.findByIdWithWorkingHours(doctorId).orElseThrow(() -> new DoctorNotFoundException("Врач не найден"));

        WorkingHour workingHour = workingHoutMapper.toWorkingHour(workingHourRequest);

        for (WorkingHour w : doctor.getWorkingHours()) {
            if (w.getDayOfWeek().equals(workingHourRequest.getDayOfWeek())) {
                throw new ValidationException("Этот день недели уже заполнен");
            }
        }

        if (workingHour.getStartTime().isAfter(workingHour.getEndTime()) ||
            workingHour.getStartTime().equals(workingHour.getEndTime())) {
            throw new ValidationException("Время начала должно быть раньше времени окончания");
        }
        if (workingHour.getStartTime().getHour() < 0 || workingHour.getEndTime().getHour() > 23) {
            throw new ValidationException("Время должно быть в пределах 00:00-23:59");
        }
        
        workingHour.setDoctor(doctor);
        workingHourRepository.save(workingHour);
    }


    @Transactional
    @CacheEvict(value = "working-hours",key = "#doctorId")
    public void deleteWorkingHour(Long doctorId,Long workingHourId) {
        WorkingHour wh = workingHourRepository.findById(workingHourId)
            .orElseThrow(() -> new WorkingHourNotFoundException("Час работы не найден"));
        
        workingHourRepository.delete(wh);
    }

    @Cacheable(value = "working-hours",key = "#doctorId")
    public List<WorkingHourResponse> getWorkingHours(Long doctorId) {
        return workingHoutMapper.toWorkingHourResponseList(workingHourRepository.findByDoctorIdOrderByDayOfWeekAscStartTimeAsc(doctorId));
    }

    public List<LocalDateTime> getAvailableSlots(Long doctorId, LocalDate date) {
        DayOfWeek dayOfWeek = date.getDayOfWeek();
        List<WorkingHour> workingHours = workingHourRepository.findByDoctorIdAndDayOfWeek(doctorId, dayOfWeek);
        
        if (workingHours.isEmpty()) {
            return List.of();
        }
        
        List<LocalDateTime> busySlots = appointmentRepository
            .findByDoctorIdAndDate(doctorId, date.atStartOfDay())
            .stream()
            .filter(a -> a.getStatus() != Appointment.AppointmentStatus.CANCELLED)
            .map(Appointment::getScheduledTime)
            .toList();
        
        List<LocalDateTime> availableSlots = new ArrayList<>();
        
        for (WorkingHour wh : workingHours) {
            LocalTime currentTime = wh.getStartTime();
            LocalTime endTime = wh.getEndTime();
            
            while (currentTime.isBefore(endTime)) {
                LocalDateTime slot = LocalDateTime.of(date, currentTime);
                
                if (!busySlots.contains(slot) &&
                    (date.isAfter(LocalDate.now()) ||
                     slot.isAfter(LocalDateTime.now().plusMinutes(30)))) {
                    availableSlots.add(slot);
                }
                
                currentTime = currentTime.plusMinutes(30);
            }
        }
        
        return availableSlots;
    }
}
