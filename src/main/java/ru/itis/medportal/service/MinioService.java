package ru.itis.medportal.service;


import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.errors.MinioException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ru.itis.medportal.config.property.MyMinioProperties;
import ru.itis.medportal.dto.response.FilePathResponse;
import ru.itis.medportal.dto.response.FileUrlResponse;
import java.util.Map;
import java.util.UUID;


@Service
public class MinioService {

    private final MinioClient minioClient;
    private final MyMinioProperties minioProperties;

    public MinioService(MinioClient minioClient, MyMinioProperties minioProperties) {
        this.minioClient = minioClient;
        this.minioProperties = minioProperties;
    }

    public FilePathResponse uploadFile(MultipartFile file, String folder) throws MinioException {
        FilePathResponse filePathResponse = new FilePathResponse();
        try {
            String originalFilename = file.getOriginalFilename();
            String extension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }

            String objectName = folder + "/" + UUID.randomUUID() + extension;

            minioClient.putObject(
                    PutObjectArgs.builder()
                            .bucket(minioProperties.getBucketName())
                            .object(objectName)
                            .stream(file.getInputStream(), file.getSize(), -1)
                            .contentType(file.getContentType())
                            .build()
            );


            filePathResponse.setFilePath(objectName);
        } catch (Exception e) {
            throw new MinioException("Ошибка сохранения файла");
        }
        return filePathResponse;
    }

    public FileUrlResponse getPresignedUrl(String objectName, int expirySeconds) throws MinioException {
        FileUrlResponse fileResponse = new FileUrlResponse();
        try {
            fileResponse.setUrl(minioClient.getPresignedObjectUrl(
                    GetPresignedObjectUrlArgs.builder()
                            .bucket(minioProperties.getBucketName())
                            .object(objectName)
                            .method(io.minio.http.Method.GET)
                            .expiry(expirySeconds)
                            .extraQueryParams(Map.of("response-content-disposition", "attachment"))
                            .build()));
        } catch (Exception e) {
            throw new MinioException("Ошибка загрузки файла");
        }
        return fileResponse;
    }

}
