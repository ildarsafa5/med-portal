package ru.itis.medportal.service;

import okhttp3.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Base64;

@Service
public class MailjetEmailService {

    private static final Logger log = LoggerFactory.getLogger(MailjetEmailService.class);
    
    private final OkHttpClient httpClient = new OkHttpClient();

    private final String apiKey;
    private final String secretKey;
    private final String fromEmail;

    public MailjetEmailService(@Value("${mailjet.api.key}") String apiKey,
                               @Value("${mailjet.api.secret}") String secretKey,
                               @Value("${mailjet.from.email}") String fromEmail) {
        this.apiKey = apiKey;
        this.secretKey = secretKey;
        this.fromEmail = fromEmail;
    }


    @Async("emailExecutor")
    public void sendEmail(String to, String subject, String htmlContent) {
        String url = "https://api.mailjet.com/v3.1/send";

        String auth = Base64.getEncoder().encodeToString((apiKey + ":" + secretKey).getBytes());

        String json = String.format("""
            {
              "Messages": [{
                "From": {"Email": "%s", "Name": "МедПортал"},
                "To": [{"Email": "%s"}],
                "Subject": "%s",
                "HTMLPart": "%s"
              }]
            }
            """, fromEmail, to, subject, htmlContent);

        Request request = new Request.Builder()
                .url(url)
                .post(RequestBody.create(json, MediaType.parse("application/json")))
                .header("Authorization", "Basic " + auth)
                .build();

        try (Response response = httpClient.newCall(request).execute()) {
            if (response.isSuccessful()) {
                log.info("Email отправлен на: {}", to);
            } else {
                String errorBody = response.body() != null ? response.body().string() : "No body";
                log.error("Ошибка Mailjet: {} - {}", response.code(), errorBody);
            }
        } catch (IOException e) {
            log.error("Ошибка соединения с Mailjet", e);
        }
    }
}