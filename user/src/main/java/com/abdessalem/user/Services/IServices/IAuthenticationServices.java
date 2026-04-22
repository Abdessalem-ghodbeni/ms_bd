package com.abdessalem.user.Services.IServices;



import com.abdessalem.user.Entity.Agent;
import com.abdessalem.user.Entity.AuthenticationResponse;
import com.abdessalem.user.Entity.Client;
import com.abdessalem.user.Entity.RefreshTokenRequest;

import java.util.HashMap;

public interface IAuthenticationServices {

    AuthenticationResponse login(String email, String password);
    AuthenticationResponse refreshToken(RefreshTokenRequest refreshToken);
    HashMap<String,String> forgetPassword(String email);
    HashMap<String,String> resetPassword(String passwordResetToken, String newPassword);
    Agent registerAgent(Agent agent);
    Client RegisterClient(Client client);

    void toggleUserStatus(Long id,Long userId);
}
