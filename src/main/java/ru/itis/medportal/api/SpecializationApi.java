package ru.itis.medportal.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import ru.itis.medportal.dto.request.SpecializationRequest;
import ru.itis.medportal.dto.response.SpecializationResponse;

@Tag(name = "Specializations", description = "API для управления специализациями (только для администратора)")
public interface SpecializationApi {

    @Operation(summary = "Обновить специализацию", description = "Только для администратора")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Специализация успешно обновлена"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Специализация не найдена")
    })
    ResponseEntity<SpecializationResponse> update(
            @Parameter(description = "ID специализации", required = true) @PathVariable Long id,
            @Parameter(description = "Данные для обновления", required = true) @RequestBody SpecializationRequest specializationRequest);

    @Operation(summary = "Создать специализацию", description = "Только для администратора")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Специализация успешно создана"),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён")
    })
    ResponseEntity<SpecializationResponse> save(
            @Parameter(description = "Данные для создания специализации", required = true) @RequestBody SpecializationRequest specializationRequest);

    @Operation(summary = "Удалить специализацию", description = "Только для администратора")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Специализация успешно удалена"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Специализация не найдена")
    })
    ResponseEntity<String> delete(
            @Parameter(description = "ID специализации", required = true) @PathVariable Long id);
}