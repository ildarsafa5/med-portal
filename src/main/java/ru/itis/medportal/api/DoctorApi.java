package ru.itis.medportal.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import ru.itis.medportal.dto.request.DoctorRegisterRequest;
import ru.itis.medportal.dto.request.DoctorUpdateRequest;
import ru.itis.medportal.dto.response.DoctorResponse;
import ru.itis.medportal.security.userdetails.BaseUserDetails;
import java.util.List;

@Tag(name = "Doctors", description = "API для управления врачами")
public interface DoctorApi {

    @Operation(summary = "Получить список врачей", description = "Публичный эндпоинт. Поддерживает фильтрацию по специализации, онлайн-консультациям и бюджетным врачам")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Список врачей успешно получен")
    })
    ResponseEntity<List<DoctorResponse>> getDoctors(
            @Parameter(description = "ID специализации для фильтрации") @RequestParam(required = false) Long specializationId,
            @Parameter(description = "Только врачи с онлайн-консультациями") @RequestParam(required = false) boolean online,
            @Parameter(description = "Только бюджетные врачи (ниже средней цены по специализации)") @RequestParam(required = false) boolean budget);

    @Operation(summary = "Обновить профиль врача", description = "Доступен только для авторизованного врача (свой профиль)")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Профиль успешно обновлён"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён")
    })
    ResponseEntity<DoctorResponse> updateDoctor(
            @Parameter(hidden = true) @AuthenticationPrincipal BaseUserDetails userDetails,
            @Parameter(description = "Данные для обновления профиля", required = true) @RequestBody DoctorUpdateRequest doctorRequest);

    @Operation(summary = "Зарегистрировать врача", description = "Публичный эндпоинт для регистрации нового врача")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Врач успешно зарегистрирован"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации")
    })
    ResponseEntity<String> registerDoctor(
            @Parameter(description = "Данные для регистрации врача", required = true) @RequestBody DoctorRegisterRequest doctorRegisterRequest);
}