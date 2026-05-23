package ru.itis.medportal.api;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import ru.itis.medportal.dto.request.FileRequest;
import ru.itis.medportal.dto.response.FilePathResponse;
import ru.itis.medportal.dto.response.FileUrlResponse;

@Tag(name = "Files", description = "API для работы с файлами (MinIO)")
public interface FileApi {

    @Operation(summary = "Загрузить файл", description = "Доступен для авторизованных врачей")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Файл успешно загружен"),
            @ApiResponse(responseCode = "400", description = "Ошибка сохранения файла"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён")
    })
    ResponseEntity<FilePathResponse> uploadFile (
            @Parameter(description = "Файл для загрузки", required = true) @RequestParam("file") MultipartFile file,
            @Parameter(description = "Папка для сохранения", required = true) @RequestParam("folder") String folder) throws Exception;

    @Operation(summary = "Получить ссылку на скачивание файла", description = "Доступен для авторизованных пользователей")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Ссылка успешно получена"),
            @ApiResponse(responseCode = "400", description = "Ошибка загрузки файла"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён")
    })
    ResponseEntity<FileUrlResponse> downloadFile (
            @Parameter(description = "Запрос с путём к файлу", required = true) @RequestBody FileRequest request) throws Exception;
}