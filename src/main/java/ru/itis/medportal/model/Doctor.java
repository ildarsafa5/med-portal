package ru.itis.medportal.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


@Entity
@Table(name = "doctors")
@PrimaryKeyJoinColumn(name = "user_id")
public class Doctor extends User {

    @Column(name = "online_consultations")
    private boolean onlineConsultations;

    @Column(name = "about_me")
    private String aboutMe;

    @Column(name = "experience_years")
    private Integer experienceYears;

    @Column(name = "price_per_visit_rub")
    private Double pricePerVisitRub;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "doctor_specialization",
            joinColumns = @JoinColumn(name = "doctor_id"),
            inverseJoinColumns = @JoinColumn(name = "spec_id")
    )
    private List<Specialization> specializations = new ArrayList<>();

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<WorkingHour> workingHours = new ArrayList<>();

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Appointment> appointments = new ArrayList<>();

    public Doctor() {
        super();
        super.setRole(Role.ROLE_DOCTOR);
    }

    public boolean isOnlineConsultations() {
        return onlineConsultations;
    }

    public void setOnlineConsultations(boolean onlineConsultations) {
        this.onlineConsultations = onlineConsultations;
    }

    public String getAboutMe() {
        return aboutMe;
    }

    public void setAboutMe(String aboutMe) {
        this.aboutMe = aboutMe;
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

    public List<Specialization> getSpecializations() {
        return specializations;
    }

    public void setSpecializations(List<Specialization> specializations) {
        this.specializations = specializations;
    }

    public List<WorkingHour> getWorkingHours() {
        return workingHours;
    }

    public void setWorkingHours(List<WorkingHour> workingHours) {
        this.workingHours = workingHours;
    }

    public List<Appointment> getAppointments() {
        return appointments;
    }

    public void setAppointments(List<Appointment> appointments) {
        this.appointments = appointments;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Doctor doctor = (Doctor) o;
        return onlineConsultations == doctor.onlineConsultations &&
                Objects.equals(getId(), doctor.getId()) &&
                Objects.equals(getEmail(), doctor.getEmail());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getId(), getEmail(), onlineConsultations);
    }
}
