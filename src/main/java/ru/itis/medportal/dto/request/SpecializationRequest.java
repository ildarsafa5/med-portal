package ru.itis.medportal.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SpecializationRequest {
    @NotBlank(message = "Название специализации обязательно")
    private String name;
    @NotBlank(message = "Описание специализации обязательно")
    @Size(max = 200, message = "Описание не должно превышать 200 символов")
    private String description;

    public String getName() {

        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
