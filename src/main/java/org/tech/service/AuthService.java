package org.tech.service;

import org.tech.dto.request.CreateUserAppRequest;
import org.tech.dto.response.UserAppResponse;

public interface AuthService {
    UserAppResponse register(CreateUserAppRequest request);
    UserAppResponse login(String username, String password);
}
