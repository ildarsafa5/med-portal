package ru.itis.medportal.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class PatientRegisterRequest extends RegisterRequest {
    @Past(message = "Дата рождения должна быть в прошлом")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Адрес обязателен")
    @Size(max = 200, message = "Адрес не должен превышать 200 символов")
    private String address;

    @NotBlank(message = "Телефон обязателен")
    @Pattern(regexp = "^\\+?[0-9\\s\\-()]{10,20}$",
            message = "Введите корректный номер телефона (например: +7 (777) 999-42-94 или 87779994294)")
    private String phone;

    @NotBlank(message = "Номер полиса обязателен")
    @Pattern(regexp = "^[0-9]{16}$|^[A-Z0-9]{10,16}$",
            message = "Номер полиса должен содержать 16 цифр (ОМС) или 10-16 символов (ДМС)")
    private String insuranceNumber;

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getInsuranceNumber() {
        return insuranceNumber;
    }

    public void setInsuranceNumber(String insuranceNumber) {
        this.insuranceNumber = insuranceNumber;
    }

}
