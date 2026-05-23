package ru.itis.medportal.dto.response;

import java.util.List;

public class DoctorResponse {

    private Long id;
    private String email;
    private String name;
    private String surname;
    private String aboutMe;
    private Boolean onlineConsultations;
    private Integer experienceYears;
    private Double pricePerVisitRub;
    private List<SpecializationResponse> specializations;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public Integer getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(Integer experienceYears) {
        this.experienceYears = experienceYears;
    }

    public Double getPricePerVisitRub() {
        return pricePerVisitRub;
    }

    public void setPricePerVisitRub(Double pricePerVisitRub) {
        this.pricePerVisitRub = pricePerVisitRub;
    }

    public List<SpecializationResponse> getSpecializations() {
        return specializations;
    }

    public void setSpecializations(List<SpecializationResponse> specializations) {
        this.specializations = specializations;
    }

}