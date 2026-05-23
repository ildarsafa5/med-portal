package ru.itis.medportal.service;


import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.medportal.dto.request.DoctorRegisterRequest;
import ru.itis.medportal.dto.request.PatientRegisterRequest;
import ru.itis.medportal.exception.ValidationException;
import ru.itis.medportal.mapper.DoctorMapper;
import ru.itis.medportal.mapper.PatientMapper;
import ru.itis.medportal.model.Doctor;
import ru.itis.medportal.model.Patient;
import ru.itis.medportal.model.Specialization;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class AuthService {

    private final PasswordEncoder passwordEncoder;
    private final PatientService patientService;
    private final DoctorService doctorService;
    private final SpecializationService specializationService;
    private final PatientMapper patientMapper;
    private final DoctorMapper doctorMapper;

    public AuthService(PasswordEncoder passwordEncoder,
                       PatientService patientService,
                       DoctorService doctorService,
                       SpecializationService specializationService,
                       PatientMapper patientMapper,
                       DoctorMapper doctorMapper) {

        this.passwordEncoder = passwordEncoder;
        this.patientService = patientService;
        this.doctorService = doctorService;
        this.specializationService = specializationService;
        this.patientMapper = patientMapper;
        this.doctorMapper = doctorMapper;
    }

    @Transactional
    public void registerPatient(PatientRegisterRequest request) {

        if (patientService.existsByEmail(request.getEmail())) {
            throw new ValidationException("Пациент с таким email уже существует");
        }

        Patient patient = patientMapper.toPatient(request);
        patient.setPassword(passwordEncoder.encode(request.getPassword()));

        patientService.save(patient);
    }

    @Transactional
    public void registerDoctor(DoctorRegisterRequest request) {

        if (doctorService.existsByEmail(request.getEmail())) {
            throw new ValidationException("Врач с таким email уже существует");
        }

        Doctor doctor = doctorMapper.toDoctor(request);
        doctor.setPassword(passwordEncoder.encode(request.getPassword()));

        if (request.getSpecializationIds() != null && !request.getSpecializationIds().isEmpty()) {
            List<Specialization> specs = request.getSpecializationIds().stream()
                    .map(id -> specializationService.findById(id))
                    .collect(Collectors.toList());
            doctor.setSpecializations(specs);
        }
        doctorService.save(doctor);
    }
}
