package spring.work.post.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdatePost {
    @Schema(defaultValue = "정말 재미있는 곶감 이야기")
    private String title;
    @Schema(defaultValue = "어느 마을에 이상한 사냥꾼이...")
    private String content;
    @Schema(defaultValue = "https://cdn.work.com/thumbnail/sample.png")
    private String thumbnailUrl;
    @Schema(defaultValue = "https://cdn.work.com/video/sample.mp4")
    private String videoUrl;
}
