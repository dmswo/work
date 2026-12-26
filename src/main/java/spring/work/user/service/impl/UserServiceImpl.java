package spring.work.user.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.work.global.constant.ExceptionCode;
import spring.work.global.exception.BusinessException;
import spring.work.global.utils.UtilService;
import spring.work.user.dto.request.UpdateUser;
import spring.work.user.dto.response.UserResponse;
import spring.work.user.entity.Users;
import spring.work.user.repository.UserRepository;
import spring.work.user.service.UserService;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UtilService utilService;

    @Transactional(readOnly = true)
    @Override
    public UserResponse getMyInfo(String userId) {
        Users user = userRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException(ExceptionCode.USER_NOT_FOUND));

        String email = utilService.decrypt(user.getEmail());
        String phone = utilService.decrypt(user.getPhone());
        String address = utilService.decrypt(user.getAddress());

        return UserResponse.from(user, email, phone, address);
    }

    @Transactional
    @Override
    public void updateMyInfo(String userId, UpdateUser request) {
        Users user = userRepository.findByUserId(userId)
                .orElseThrow(() -> new BusinessException(ExceptionCode.USER_NOT_FOUND));

        user.updateProfile(
                request.getNickname(),
                utilService.encrypt(request.getEmail()),
                utilService.encrypt(request.getPhone()),
                utilService.encrypt(request.getAddress()),
                request.getProfileImageUrl());
    }
}
