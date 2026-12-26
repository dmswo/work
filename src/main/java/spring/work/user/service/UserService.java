package spring.work.user.service;

import spring.work.user.dto.request.UpdateUser;
import spring.work.user.dto.response.UserResponse;

public interface UserService {
    UserResponse getMyInfo(String userId);

    void updateMyInfo(String userId, UpdateUser request);
}
