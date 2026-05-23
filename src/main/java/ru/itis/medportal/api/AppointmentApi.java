package ru.itis.medportal.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import ru.itis.medportal.dto.request.AppointmentRequest;
import ru.itis.medportal.dto.response.AppointmentResponse;
import ru.itis.medportal.security.userdetails.BaseUserDetails;

@Tag(name = "Appointments", description = "API для управления записями на приём")
public interface AppointmentApi {

    @Operation(summary = "Создать новую запись", description = "Доступен только для авторизованных пациентов")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Запись успешно создана"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён")
    })
    ResponseEntity<AppointmentResponse> createAppointment(
            @Parameter(description = "Данные для создания записи", required = true) @RequestBody AppointmentRequest request,
            @Parameter(hidden = true) @AuthenticationPrincipal BaseUserDetails user);

    @Operation(summary = "Отменить запись", description = "Доступен для пациента (своя запись) или врача (своя запись)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Запись успешно отменена"),
            @ApiResponse(responseCode = "404", description = "Запись не найдена"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён")
    })
    ResponseEntity<String> cancelAppointment(
            @Parameter(description = "ID записи", required = true) @PathVariable Long id,
            @Parameter(hidden = true) @AuthenticationPrincipal BaseUserDetails userDetails);

    @Operation(summary = "Подтвердить запись", description = "Доступен только для врача (своя запись)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Запись подтверждена"),
            @ApiResponse(responseCode = "404", description = "Запись не найдена"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён")
    })
    ResponseEntity<String> confirmAppointment(
            @Parameter(description = "ID записи", required = true) @PathVariable Long id);

    @Operation(summary = "Завершить запись", description = "Доступен только для врача (своя запись)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Запись завершена"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации"),
            @ApiResponse(responseCode = "404", description = "Запись не найдена"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён")
    })
    ResponseEntity<String> completeAppointment(
            @Parameter(description = "ID записи", required = true) @PathVariable Long id,
            @Parameter(description = "Данные с рекомендациями", required = true) @RequestBody AppointmentRequest appointmentRequest);

    @Operation(summary = "Начать приём", description = "Доступен только для врача (своя запись)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Приём начат"),
            @ApiResponse(responseCode = "404", description = "Запись не найдена"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён")
    })
    ResponseEntity<String> startAppointment(
            @Parameter(description = "ID записи", required = true) @PathVariable Long id);
}