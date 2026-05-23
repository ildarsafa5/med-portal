package ru.itis.medportal.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.medportal.model.WorkingHour;
import java.time.DayOfWeek;
import java.util.List;



public interface WorkingHourRepository extends JpaRepository<WorkingHour, Long> {

    List<WorkingHour> findByDoctorIdAndDayOfWeek(Long doctorId, DayOfWeek dayOfWeek);

    List<WorkingHour> findByDoctorIdOrderByDayOfWeekAscStartTimeAsc(Long doctorId);
}
