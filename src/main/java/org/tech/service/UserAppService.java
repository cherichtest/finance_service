package org.tech.service;

import org.tech.dto.response.UserAppResponse;

import java.util.List;

public interface UserAppService {
    UserAppResponse getByUsername(String username);

    List<UserAppResponse> getAllUsers();

    void deleteUser(String username);
}