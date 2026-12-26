package spring.work.global.file.config;

import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import spring.work.global.file.FileStorageProperties;

import java.nio.file.Path;

@Configuration
@RequiredArgsConstructor
public class FileStorageConfig implements WebMvcConfigurer {

    private final FileStorageProperties fileStorageProperties;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/files/thumbnail/**")
                .addResourceLocations(toLocation(fileStorageProperties.getThumbnailDir()));

        registry.addResourceHandler("/files/video/**")
                .addResourceLocations(toLocation(fileStorageProperties.getVideoDir()));

        registry.addResourceHandler("/files/profile/**")
                .addResourceLocations(toLocation(fileStorageProperties.getProfileDir()));
    }

    private String toLocation(String dir) {
        return Path.of(dir)
                .toAbsolutePath()
                .normalize()
                .toUri()
                .toString();
    }
}
