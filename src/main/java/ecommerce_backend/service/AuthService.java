package ecommerce_backend.service;

import ecommerce_backend.dto.AuthResponse;
import ecommerce_backend.dto.UserLoginRequest;
import ecommerce_backend.dto.UserRegistrationRequest;

public interface AuthService {

    AuthResponse register(UserRegistrationRequest request);

    AuthResponse login(UserLoginRequest request);
}
