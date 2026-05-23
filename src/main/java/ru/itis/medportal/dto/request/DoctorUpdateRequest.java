package ru.itis.medportal.dto.request;

import jakarta.validation.constraints.*;
import java.util.List;


public class DoctorUpdateRequest {
    @NotBlank(message = "Имя обязательно")
    private String name;

    @NotBlank(message = "Фамилия обязательна")
    private String surname;

    @Size(max=500,message = "Текст не должен превышать 500 символов")
    private String aboutMe;
    @NotNull(message = "Укажите, доступны ли онлайн консультации")
    private Boolean onlineConsultations;

    @NotNull(message = "Цена приёма обязательна")
    @Positive(message = "Цена приёма должна быть больше 0")
    @DecimalMin(value = "100.0", message = "Минимальная цена приёма 100 ₽")
    @DecimalMax(value = "50000.0", message = "Максимальная цена приёма 50000 ₽")
    private Double pricePerVisitRub;

    @NotNull(message = "Опыт работы обязателен")
    @Min(value = 0, message = "Опыт работы не может быть отрицательным")
    @Max(value = 70, message = "Опыт работы не может превышать 70 лет")
    private Integer experienceYears;

    @NotNull(message = "Выберите хотя бы одну специализацию")
    @Size(min = 1, message = "Выберите хотя бы одну специализацию")
    private List<Long> specializationIds;

    public String getAboutMe() {
        return aboutMe;
    }

    public void setAboutMe(String aboutMe) {
        this.aboutMe = aboutMe;
    }

    public Boolean getOnlineConsultations() {
        return onlineConsultations;
    }

    public void setOnlineConsultations(Boolean onlineConsultations) {
        this.onlineConsultations = onlineConsultations;
    }

    public Double getPricePerVisitRub() {
        return pricePerVisitRub;
    }

    public void setPricePerVisitRub(Double pricePerVisitRub) {
        this.pricePerVisitRub = pricePerVisitRub;
    }

    public Integer getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(Integer experienceYears) {
        this.experienceYears = experienceYears;
    }

    public List<Long> getSpecializationIds() {
        return specializationIds;
    }

    public void setSpecializationIds(List<Long> specializationIds) {
        this.specializationIds = specializationIds;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }
}
