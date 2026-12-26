package spring.work.user.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateUser {
    @Schema(defaultValue = "도토리국수")
    @NotBlank(message = "닉네임이 비어있습니다.")
    private String nickname;

    @Schema(defaultValue = "dmswo106@naver.com")
    @NotBlank(message = "이메일이 비어있습니다.")
    private String email;

    @Schema(defaultValue = "01012345678")
    @NotBlank(message = "전화번호가 비어있습니다.")
    private String phone;

    @Schema(defaultValue = "서울시 성북구 종암로2837가길78 이리저리아파트 101동 832호")
    @NotBlank(message = "주소가 비어있습니다.")
    private String address;

    @Schema(description = "프로필 이미지 URL", defaultValue = "http://localhost:8080/files/profile/sample.png")
    private String profileImageUrl;
}
