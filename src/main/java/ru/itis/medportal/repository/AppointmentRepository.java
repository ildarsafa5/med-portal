package ru.itis.medportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.itis.medportal.model.Appointment;
import ru.itis.medportal.model.Appointment.AppointmentStatus;
import java.time.LocalDateTime;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long>, JpaSpecificationExecutor<Appointment> {

    @Query("SELECT a FROM Appointment a LEFT JOIN FETCH a.doctor d LEFT JOIN FETCH a.patient p WHERE p.id=:patientId")
    List<Appointment> findByPatientId(Long patientId);

    @Query("SELECT a FROM Appointment a LEFT JOIN FETCH a.doctor d LEFT JOIN FETCH a.patient p WHERE d.id=:doctorId")
    List<Appointment> findByDoctorId(Long doctorId);


    @Query("SELECT COUNT(a) > 0 FROM Appointment a WHERE a.doctor.id = :doctorId " +
           "AND a.scheduledTime = :scheduledTime AND a.status != :excludedStatus")
    boolean isTimeSlotBusy(Long doctorId, LocalDateTime scheduledTime, AppointmentStatus excludedStatus);


    @Query("SELECT a FROM Appointment a WHERE a.doctor.id = :doctorId " +
           "AND FUNCTION('DATE', a.scheduledTime) = FUNCTION('DATE', :date)")
    List<Appointment> findByDoctorIdAndDate(Long doctorId, LocalDateTime date);
}
