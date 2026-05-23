package ru.itis.medportal.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import ru.itis.medportal.model.Doctor;
import java.util.List;
import java.util.Optional;


public interface DoctorRepository extends JpaRepository<Doctor, Long>, JpaSpecificationExecutor<Doctor> {

    @Query("SELECT d FROM Doctor d LEFT JOIN FETCH d.specializations s WHERE d.id =:id")
    Optional<Doctor> findByIdWithSpecializations(Long id);

    @Query("SELECT d FROM Doctor d LEFT JOIN FETCH d.workingHours w WHERE d.id=:id")
    Optional<Doctor> findByIdWithWorkingHours(Long id);

    @Query("SELECT DISTINCT d FROM Doctor d LEFT JOIN FETCH d.specializations s WHERE s.id = :specId")
    List<Doctor> findBySpecializationId(Long specId);

    @Query("SELECT d FROM Doctor d LEFT JOIN FETCH d.specializations WHERE d.onlineConsultations = true")
    List<Doctor> findOnlineDoctors();

    @Query("SELECT d FROM Doctor d LEFT JOIN FETCH d.specializations WHERE d.pricePerVisitRub < " +
           "(SELECT AVG(d2.pricePerVisitRub) FROM Doctor d2 JOIN d2.specializations s2 WHERE s2 MEMBER OF d.specializations)")
    List<Doctor> findDoctorsWithPriceBelowAverage();

    boolean existsByEmail(String email);
}
