package spring.work.user.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring.work.global.constant.ResultCode;
import spring.work.global.dto.ApiResponse;
import spring.work.global.security.auth.AuthUser;
import spring.work.user.dto.request.UpdateUser;
import spring.work.user.dto.response.UserResponse;
import spring.work.user.service.UserService;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/user")
@Tag(name="/user", description = "유저 관련 API")
public class UserController {

    private final UserService userService;

    @Operation(summary = "내 정보 조회 API", description = "계정 설정 화면에서 사용할 로그인한 유저의 정보 조회 API")
    @GetMapping("/me")
    public ApiResponse<UserResponse> getMyInfo(@AuthenticationPrincipal AuthUser authUser) {
        return ApiResponse.successResponse(userService.getMyInfo(authUser.getUserId()));
    }

    @Operation(summary = "내 정보 수정 API", description = "계정 설정 화면에서 사용할 로그인한 유저의 정보 수정 API")
    @PatchMapping("/me")
    public ApiResponse<Void> updateMyInfo(@RequestBody @Valid UpdateUser request,
                                           @AuthenticationPrincipal AuthUser authUser) {
        userService.updateMyInfo(authUser.getUserId(), request);
        return ApiResponse.successResponse(ResultCode.OK);
    }
}
