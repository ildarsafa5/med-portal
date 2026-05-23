package ru.itis.medportal.config.property;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MyMinioProperties {

    private final String url;
    private final String accessKey;
    private final String secretKey;
    private final String bucketName;


    public MyMinioProperties(@Value("${minio.url}")String url,
                             @Value("${minio.access-key}")String accessKey,
                             @Value("${minio.secret-key}") String secretKey,
                             @Value("${minio.bucket}") String bucketName) {
        this.url = url;
        this.accessKey = accessKey;
        this.secretKey = secretKey;
        this.bucketName = bucketName;
    }

    public String getUrl() {
        return url;
    }

    public String getAccessKey() {
        return accessKey;
    }

    public String getSecretKey() {
        return secretKey;
    }

    public String getBucketName() {
        return bucketName;
    }
}

