package ru.itis.medportal.service;


import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.itis.medportal.dto.request.PatientUpdateRequest;
import ru.itis.medportal.dto.response.PatientResponse;
import ru.itis.medportal.mapper.PatientMapper;
import ru.itis.medportal.model.Patient;
import ru.itis.medportal.model.User;
import ru.itis.medportal.exception.PatientNotFoundException;
import ru.itis.medportal.repository.PatientRepository;
import java.time.LocalDateTime;

@Service
@Transactional(readOnly = true)
public class PatientService {

    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;

    public PatientService(PatientRepository patientRepository,
                          PatientMapper patientMapper) {
        this.patientRepository = patientRepository;
        this.patientMapper = patientMapper;
    }

    public Patient findById(Long id) {
        return patientRepository.findById(id).orElseThrow(() -> new PatientNotFoundException("Пациент не найден"));
    }

    @Cacheable(value = "patients", key = "#id")
    public PatientResponse findPatientById(Long id) {
        return patientMapper.toPatientResponse(findById(id));
    }

    @Transactional
    @CachePut(value = "patients",key = "#result.id")
    public PatientResponse save(Patient patient) {
        patient.setRole(User.Role.ROLE_PATIENT);
        patient.setCreatedAt(LocalDateTime.now());
        return patientMapper.toPatientResponse(patientRepository.save(patient));
    }


    @Transactional
    @CachePut(value = "patients", key = "#id")
    public PatientResponse update(Long id, PatientUpdateRequest patientDetails) {
        Patient patient = findById(id);

        patient.setName(patientDetails.getName());
        patient.setSurname(patientDetails.getSurname());
        patient.setDateOfBirth(patientDetails.getDateOfBirth());
        patient.setAddress(patientDetails.getAddress());
        patient.setPhone(patientDetails.getPhone());
        patient.setInsuranceNumber(patientDetails.getInsuranceNumber());

        return patientMapper.toPatientResponse(patient);
    }

    public boolean existsByEmail(String email) {
        return patientRepository.existsByEmail(email);
    }
}
