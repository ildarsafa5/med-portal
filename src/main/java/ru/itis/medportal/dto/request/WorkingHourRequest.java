package ru.itis.medportal.dto.request;



import jakarta.validation.constraints.NotNull;
import java.time.DayOfWeek;
import java.time.LocalTime;


public class WorkingHourRequest {
    @NotNull(message = "День недели обязателен")
    private DayOfWeek dayOfWeek;
    @NotNull(message = "Время начала работы обязательно")
    private LocalTime startTime;
    @NotNull(message = "Время окончания работы обязательно")
    private LocalTime endTime;

    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }

    public void setDayOfWeek(DayOfWeek dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }
}
