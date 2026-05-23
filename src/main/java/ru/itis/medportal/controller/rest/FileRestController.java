package ru.itis.medportal.controller.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ru.itis.medportal.api.FileApi;
import ru.itis.medportal.dto.response.FilePathResponse;
import ru.itis.medportal.dto.response.FileUrlResponse;
import ru.itis.medportal.dto.request.FileRequest;
import ru.itis.medportal.service.MinioService;


@RestController
@RequestMapping("/files")
public class FileRestController implements FileApi {

    private final MinioService minioService;

    public FileRestController(MinioService minioService) {
        this.minioService = minioService;
    }

    @PostMapping("/upload")
    public ResponseEntity<FilePathResponse> uploadFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("folder") String folder) throws Exception {
        return ResponseEntity.ok(minioService.uploadFile(file, folder));
    }

    @PostMapping("/download")
    public ResponseEntity<FileUrlResponse> downloadFile(@RequestBody FileRequest request) throws Exception {
        String filePath = request.getFilePath();
        System.out.println("Download requested for: " + filePath);
            FileUrlResponse url = minioService.getPresignedUrl(filePath, 3600);
            System.out.println("Generated URL: " + url);
            return ResponseEntity.ok(url);
    }
}