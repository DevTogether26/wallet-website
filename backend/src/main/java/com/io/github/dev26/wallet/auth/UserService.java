package com.io.github.dev26.wallet.auth;

import java.util.Locale;


import org.springframework.http.HttpStatus;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.io.github.dev26.wallet.auth.model.AppUser;
import com.io.github.dev26.wallet.auth.model.RegisterRequest;
import com.io.github.dev26.wallet.auth.model.UserResponse;



@Service
public class UserService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    

    public UserService(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }


    // 註冊
    @Transactional
    public UserResponse register(RegisterRequest request) {
        String username = request.username().trim().toLowerCase(Locale.ROOT);

        // 先檢查username是否已存在，能給使用者友善的錯誤訊息
        if (appUserRepository.existsByUsername(username)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "帳號已被使用");
        }

        AppUser saved = appUserRepository.save(
            new AppUser(username, passwordEncoder.encode(request.password())));

        return new UserResponse(saved.getId(), saved.getUsername());
    }


    
}
