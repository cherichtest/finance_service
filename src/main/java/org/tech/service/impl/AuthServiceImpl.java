package org.tech.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tech.dto.request.CreateUserAppRequest;
import org.tech.dto.response.UserAppResponse;
import org.tech.entity.UserApp;
import org.tech.entity.enums.Role;
import org.tech.exception.UserAlreadyExistException;
import org.tech.mapper.UserAppMapper;
import org.tech.repository.UserAppRepository;
import org.tech.service.AuthService;

@RequiredArgsConstructor
@Service
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final UserAppRepository userAppRepository;
    private final UserAppMapper userAppMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserAppResponse register(CreateUserAppRequest request) {
        log.debug("Create new User. Username: {}", request.username());
        if (userAppRepository.exists(request.username())) {
            throw new UserAlreadyExistException("User Already Exist");
        }

        UserApp user = userAppMapper.toEntity(request);
        user.setRole(Role.USER);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        log.debug("Saved new User. Username: {}", request.username());
        return userAppMapper.toResponse(userAppRepository.save(user));
    }

    @Override
    @Transactional
    public UserAppResponse login(String username, String password) {
        return null;
    }
}
