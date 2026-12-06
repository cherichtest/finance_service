package org.tech.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tech.dto.response.UserAppResponse;
import org.tech.entity.UserApp;
import org.tech.exception.NotFoundException;
import org.tech.mapper.UserAppMapper;
import org.tech.repository.UserAppRepository;
import org.tech.service.UserAppService;

import java.util.List;

@RequiredArgsConstructor
@Service
@Slf4j
public class UserAppServiceImpl implements UserAppService {

    private final UserAppRepository userAppRepository;
    private final UserAppMapper userAppMapper;

    @Override
    @Transactional(readOnly = true)
    public UserAppResponse getByUsername(String username) {
        log.debug("Fetching user profile by username: {}", username);
        UserApp user = userAppRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found with username: " + username));
        return userAppMapper.toResponse(user);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserAppResponse> getAllUsers() {
        log.debug("Fetching all users list");
        return userAppRepository.findAll().stream()
                .map(userAppMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public void deleteUser(String username) {
        log.debug("Deleting user by username: {}", username);
        UserApp user = userAppRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found with username: " + username));
        userAppRepository.delete(user);
        log.debug("User successfully deleted: {}", username);
    }
}