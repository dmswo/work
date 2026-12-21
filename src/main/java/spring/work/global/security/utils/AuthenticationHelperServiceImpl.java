package spring.work.global.security.utils;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import spring.work.global.constant.ExceptionCode;
import spring.work.global.dto.TokenInfo;
import spring.work.global.exception.BusinessException;
import spring.work.global.redis.TokenRedisRepository;
import spring.work.global.security.auth.AuthUser;
import spring.work.global.security.jwt.JwtTokenProvider;
import spring.work.user.dto.request.Login;

import java.time.Duration;
import java.util.Collections;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthenticationHelperServiceImpl implements AuthenticationHelperService {

    private final TokenRedisRepository tokenRedisRepository;
    private final AuthenticationManagerBuilder authenticationManagerBuilder;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    public String getToken(String redisKey) {
        return tokenRedisRepository.getValues(redisKey);
    }

    @Override
    public void setToken(String redisKey, String token, Duration duration) {
        tokenRedisRepository.setValues(redisKey, token, duration);
    }

    @Override
    public TokenInfo processLoginAndReturnToken(Login login) {
        // 인증 시도
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(login.getUserId(), login.getPassword());

        // authenticate 메소드 실행 시 AuthUserDetailsService의 loadUserByUsername 메서드가 실행됨.
        Authentication authentication;
        try {
            authentication = authenticationManagerBuilder.getObject().authenticate(authenticationToken);
        } catch (InternalAuthenticationServiceException | BadCredentialsException e) {
            // 아이디/비밀번호 중 무엇이 틀렸는지 노출하지 않도록 동일한 메시지로 통일
            throw new BusinessException(ExceptionCode.LOGIN_FAILED);
        }

        // 토큰 생성
        TokenInfo tokenInfo = jwtTokenProvider.generateToken(authentication);

        // 인증 정보 저장(redis 및 SecurityContext)
        setAuthenticationToRedis(authentication, login.getUserId(), tokenInfo.getRefreshToken());

        return tokenInfo;
    }

    @Override
    public void saveAuthentication(Authentication authentication, String token) {
        AuthUser authUser = (AuthUser) authentication.getPrincipal();
        String redisKey = authUser.getUserId();

        // 토큰 검증
        checkTokenStatus(redisKey, token);
        // 인증정보 SecurityContext 저장
        setAuthentication(authentication);
    }

    @Override
    public void logout(HttpServletRequest request) {
        String token = jwtTokenProvider.resolveToken(request);
        Authentication authentication = jwtTokenProvider.getAuthentication(token);
        AuthUser authUser = (AuthUser) authentication.getPrincipal();

        // 블랙리스트(로그아웃 된 토큰) 저장 및 레디스 토큰 삭제
        setBlackListTokenAndDeleteToken(token, authUser.getUserId());
    }

    @Override
    public TokenInfo reissue(HttpServletRequest request) {
        String token = jwtTokenProvider.resolveToken(request);

        // RefreshToken 검증
        jwtTokenProvider.validateToken(token);

        // 신규 Refresh 토큰 및 Access 토큰 발급
        Authentication authentication = jwtTokenProvider.getAuthentication(token);
        AuthUser authUser = (AuthUser) authentication.getPrincipal();
        authUser.setDefaultInfo(authUser);
        TokenInfo tokenInfo = jwtTokenProvider.generateToken(authentication);

        // 인증정보 redis 및 securityContext에 저장
        setAuthenticationToRedis(authentication, authentication.getName(), tokenInfo.getRefreshToken());
        return tokenInfo;
    }

    @Override
    public void setTemporaryAuthentication(String userId) {

        Authentication authentication =
                new UsernamePasswordAuthenticationToken(
                        userId,
                        null,
                        Collections.emptyList()
                );

        SecurityContextHolder.getContext()
                .setAuthentication(authentication);
    }

    @Override
    public void clearAuthentication() {
        SecurityContextHolder.clearContext();
    }

    private void checkTokenStatus(String redisKey, String token) {
        checkEmpty(token);
        checkLoggedOut(token);
        checkExpired(redisKey);
    }

    private void checkEmpty(String token) {
        if (token == null) {
            throw new BusinessException(ExceptionCode.TOKEN_EXPIRE);
        }
    }

    private void checkLoggedOut(String token) {
        String values = tokenRedisRepository.getValues(token);
        if ("logout".equals(values))
            throw new BusinessException(ExceptionCode.TOKEN_LOGOUT);
    }

    private void checkExpired(String redisKey) {
        String token = getToken(redisKey);
        checkEmpty(token);
    }

    private void setAuthentication(Authentication authentication) {
        SecurityContextHolder.getContext().setAuthentication(authentication);
    }

    private void setAuthenticationToRedis(Authentication authentication, String redisKey, String token) {
        // Refresh Token 추적용 저장 - Refresh Token 수명과 동일하게 TTL 설정
        setToken(redisKey, token, Duration.ofMillis(JwtTokenProvider.REFRESH_TOKEN_EXPIRE_TIME));

        // 인증정보 SecurityContext 저장
        setAuthentication(authentication);
    }

    private void setBlackListTokenAndDeleteToken(String token, String userId) {
        // 블랙리스트 등록 - 로그아웃된 토큰이 어차피 살아있었을 Access Token 수명만큼만 TTL 설정
        setToken(token, "logout", Duration.ofMillis(JwtTokenProvider.ACCESS_TOKEN_EXPIRE_TIME));
        tokenRedisRepository.deleteValues(userId);
    }
}
