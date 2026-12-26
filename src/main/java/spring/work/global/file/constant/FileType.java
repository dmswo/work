package spring.work.global.file.constant;

import lombok.Getter;

import java.util.Set;

@Getter
public enum FileType {
    THUMBNAIL("thumbnail", 5L * 1024 * 1024, Set.of("image/png", "image/jpeg", "image/webp")),
    VIDEO("video", 300L * 1024 * 1024, Set.of("video/mp4", "video/webm", "video/quicktime")),
    PROFILE("profile", 5L * 1024 * 1024, Set.of("image/png", "image/jpeg", "image/webp"));

    private final String directory;
    private final long maxSize;
    private final Set<String> allowedContentTypes;

    FileType(String directory, long maxSize, Set<String> allowedContentTypes) {
        this.directory = directory;
        this.maxSize = maxSize;
        this.allowedContentTypes = allowedContentTypes;
    }
}
