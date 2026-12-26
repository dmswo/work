package spring.work.global.file.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FileUploadResponse {

    @Schema(description = "업로드된 파일 URL")
    private String url;

    public static FileUploadResponse from(String url) {
        return FileUploadResponse.builder()
                .url(url)
                .build();
    }
}
