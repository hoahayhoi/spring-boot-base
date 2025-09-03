package com.app.forever_learn.infrastructure.config;

import com.app.forever_learn.infrastructure.properties.FileStorageProperties;
import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@AllArgsConstructor
@Configuration
public class FileStorageConfig implements WebMvcConfigurer {

    private final FileStorageProperties fileStorageProperties;

    @Bean
    public Path createUploadDirectory() throws IOException {
        Path uploadPath = Paths.get(fileStorageProperties.getUploadDir());
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }
        return uploadPath;
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/static/files/**")
                .addResourceLocations("file:" + fileStorageProperties.getUploadDir() + "/");
    }
}
