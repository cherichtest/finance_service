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
import org.tech.exception.NotFoundException;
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
        if (userAppRepository.existsByUsername(request.username())) {
            throw new UserAlreadyExistException("User Already Exist");
        }

        UserApp user = userAppMapper.toEntity(request);
        user.setRole(Role.USER);
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        UserApp savedUser = userAppRepository.save(user);

        log.debug("Saved new User. Username: {}", savedUser.getUsername());
        return userAppMapper.toResponse(savedUser);
    }

    @Override
    @Transactional(readOnly = true)
    public UserAppResponse login(String username, String password) {
        log.debug("Attempting to login user with username: {}", username);

        UserApp user = userAppRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found with username: " + username));

        if (!passwordEncoder.matches(password, user.getPassword())) {
            log.warn("Failed login attempt for username: {} - invalid password", username);
            throw new NotFoundException("Invalid password");
        }

        log.debug("User successfully logged in: {}", username);
        return userAppMapper.toResponse(user);
    }
}