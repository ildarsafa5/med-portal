package ru.itis.medportal.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RequestBody;
import ru.itis.medportal.dto.request.PatientRegisterRequest;
import ru.itis.medportal.dto.request.PatientUpdateRequest;
import ru.itis.medportal.dto.response.PatientResponse;
import ru.itis.medportal.security.userdetails.BaseUserDetails;

@Tag(name = "Patients", description = "API для управления пациентами")
public interface PatientApi {

    @Operation(summary = "Обновить профиль пациента", description = "Доступен только для авторизованного пациента (свой профиль)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Профиль успешно обновлён"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
    })
    ResponseEntity<PatientResponse> updatePatient(
            @Parameter(hidden = true) @AuthenticationPrincipal BaseUserDetails userDetails,
            @Parameter(description = "Данные для обновления профиля", required = true) @RequestBody PatientUpdateRequest patient);

    @Operation(summary = "Зарегистрировать пациента", description = "Публичный эндпоинт для регистрации нового пациента")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Пациент успешно зарегистрирован"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации")
    })
    ResponseEntity<String> registerPatient(
            @Parameter(description = "Данные для регистрации пациента", required = true) @RequestBody PatientRegisterRequest patientRegisterRequest);
}