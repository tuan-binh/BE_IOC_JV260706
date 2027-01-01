package org.example.identityservice.models.services;

import org.example.identityservice.models.dto.requests.LoginReq;
import org.example.identityservice.models.dto.requests.RefreshReq;
import org.example.identityservice.models.dto.requests.RegisterReq;
import org.example.identityservice.models.dto.responses.JwtRes;

public interface AuthService {

    void register(RegisterReq req);

    JwtRes login(LoginReq req);

    JwtRes refreshToken(RefreshReq req);

    void logout(String accessToken);
}
