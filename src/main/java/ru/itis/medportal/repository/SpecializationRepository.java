package ru.itis.medportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.medportal.model.Specialization;


public interface SpecializationRepository extends JpaRepository<Specialization, Long> {
}
