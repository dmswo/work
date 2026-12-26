package spring.work.global.file;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import spring.work.global.file.constant.FileType;

@Component
public class FileStorageProperties {

    @Value("${file.thumbnail-dir}")
    @Getter
    private String thumbnailDir;

    @Value("${file.video-dir}")
    @Getter
    private String videoDir;

    @Value("${file.profile-dir}")
    @Getter
    private String profileDir;

    @Value("${file.base-url}")
    @Getter
    private String baseUrl;

    public String getDirectory(FileType type) {
        return switch (type) {
            case THUMBNAIL -> thumbnailDir;
            case VIDEO -> videoDir;
            case PROFILE -> profileDir;
        };
    }
}
