package spring.work.post.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import spring.work.post.entity.Post;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PostResponse {
    private Long seq;
    private String title;
    private String content;
    private String thumbnailUrl;
    private String videoUrl;
    private Long viewCnt;
    private Long commentCnt;

    public static PostResponse from(Post post, long commentCnt) {
        return PostResponse.builder()
                .seq(post.getSeq())
                .title(post.getTitle())
                .content(post.getContent())
                .thumbnailUrl(post.getThumbnailUrl())
                .videoUrl(post.getVideoUrl())
                .viewCnt(post.getViewCnt())
                .commentCnt(commentCnt)
                .build();
    }
}
