package ru.itis.medportal.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class AppointmentRequest {

    private Long doctorId;

    @Future(message = "Время приёма должно быть в будущем")
    private LocalDateTime scheduledTime;

    @Size(max = 500, message = "Жалобы не должны превышать 500 символов")
    private String complaints;

    @Size(max = 500, message = "Рекомендации не должны превышать 500 символов")
    private String recomendation;

    private String documentPath;


    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(LocalDateTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public String getComplaints() {
        return complaints;
    }

    public void setComplaints(String complaints) {
        this.complaints = complaints;
    }

    public String getDocumentPath() {
        return documentPath;
    }

    public void setDocumentPath(String documentPath) {
        this.documentPath = documentPath;
    }

    public String getRecomendation() {
        return recomendation;
    }

    public void setRecomendation(String recomendation) {
        this.recomendation = recomendation;
    }
}