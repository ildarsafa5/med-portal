package ru.itis.medportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.medportal.model.Patient;


public interface PatientRepository extends JpaRepository<Patient, Long> {

    boolean existsByEmail(String email);
}
