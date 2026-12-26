package spring.work.user.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import spring.work.user.entity.Users;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    @Schema(description = "유저 ID")
    private String userId;

    @Schema(description = "닉네임")
    private String nickname;

    @Schema(description = "이메일")
    private String email;

    @Schema(description = "전화번호")
    private String phone;

    @Schema(description = "주소")
    private String address;

    @Schema(description = "프로필 이미지 URL")
    private String profileImageUrl;

    public static UserResponse from(Users user, String email, String phone, String address) {
        return UserResponse.builder()
                .userId(user.getUserId())
                .nickname(user.getNickname())
                .email(email)
                .phone(phone)
                .address(address)
                .profileImageUrl(user.getProfileImageUrl())
                .build();
    }
}
