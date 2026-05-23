package ru.itis.medportal.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import ru.itis.medportal.converter.StringToLocalDateConverter;


@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final StringToLocalDateConverter localDateConverter;

    public WebConfig(StringToLocalDateConverter localDateConverter) {
        this.localDateConverter = localDateConverter;
    }

    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(localDateConverter);
    }
}
