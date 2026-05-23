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
import ru.itis.medportal.dto.request.WorkingHourRequest;
import ru.itis.medportal.security.userdetails.BaseUserDetails;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Tag(name = "Working Hours", description = "API для управления рабочими часами врачей")
public interface WorkingHourApi {

    @Operation(summary = "Добавить рабочий час", description = "Доступен только для авторизованного врача")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Рабочий час успешно добавлен"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён")
    })
    ResponseEntity<String> addWorkingHour(
            @Parameter(hidden = true) @AuthenticationPrincipal BaseUserDetails userDetails,
            @Parameter(description = "Данные рабочего часа", required = true) @RequestBody WorkingHourRequest workingHourRequest);

    @Operation(summary = "Удалить рабочий час", description = "Доступен только для врача-владельца")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Рабочий час успешно удалён"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Рабочий час не найден")
    })
    ResponseEntity<String> deleteWorkingHour(
            @Parameter(hidden = true) @AuthenticationPrincipal BaseUserDetails userDetails,
            @Parameter(description = "ID рабочего часа", required = true) @PathVariable Long id);

    @Operation(summary = "Получить доступные слоты для записи", description = "Доступен для авторизованного пациента")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список доступных слотов получен"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Врач не найден")
    })
    ResponseEntity<List<LocalDateTime>> getAvailableSlots (
            @Parameter(description = "ID врача", required = true) @PathVariable Long doctorId,
            @Parameter(description = "Дата (в формате yyyy-MM-dd)", required = true) @PathVariable LocalDate date);
}