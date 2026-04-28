package com.abdessalem.user.Services.ServiceImp;


import com.abdessalem.user.Entity.*;
import com.abdessalem.user.Exception.RessourceNotFound;
import com.abdessalem.user.Repository.IAgentRepository;
import com.abdessalem.user.Repository.IClientRepository;
import com.abdessalem.user.Repository.IUserRepository;
import com.abdessalem.user.Services.IServices.IAuthenticationServices;

import com.abdessalem.user.Services.IServices.IJWTServices;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Optional;



@Service
@Slf4j
@RequiredArgsConstructor
public class IAuthenticationServicesImp implements IAuthenticationServices {

    private final IUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final IJWTServices jwtServices;
    private final IAgentRepository agentRepository;
    private final IClientRepository clientRepository;


    @Override
    public Agent registerAgent(Agent agent) {

        if (userRepository.findByEmail(agent.getEmail()).isPresent()) {
            throw new IllegalArgumentException("un agent avec cet email existe déja");
        }
        agent.setIsActive(true);
        agent.setPassword(passwordEncoder.encode(agent.getPassword()));
        return agentRepository.save(agent);
    }



    @Override
    @Transactional
    public void toggleUserStatus(Long id,Long userId) {
        userRepository.findById(userId).orElseThrow(() -> new RessourceNotFound("Utilisateur avec l'ID " + userId + " n'existe pas."));
        Optional<User> utilisateurOptional = userRepository.findById(id);
        if (utilisateurOptional.isPresent()) {
            User utilisateur = utilisateurOptional.get();
            utilisateur.setIsActive(!utilisateur.getIsActive());

            User utilisateurUpdated=  userRepository.save(utilisateur);

        } else {
            throw new RuntimeException("Utilisateur non trouvé avec l'ID : " + id);
        }

    }

    @Override
    public AuthenticationResponse login(String email, String password) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
        var user = userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found"));
        var jwt = jwtServices.generateToken(user);
        var refreshToken = jwtServices.generateRefreshToken(new HashMap<>(), user);

        AuthenticationResponse authenticationResponse = new AuthenticationResponse();

        authenticationResponse.setAccessToken(jwt);
        authenticationResponse.setRefreshToken(refreshToken);

        if (user.getRole() == Role.AGENT) {
            Agent agent = (Agent) user;
            Agent agentDto = convertToAgentDto(agent);
            authenticationResponse.setUserDetails(agentDto);
        }
        else if (user.getRole()==Role.CLIENT) {
            Client client = (Client) user;
            Client etudiantDto = convertToclientDto(client);
            authenticationResponse.setUserDetails(etudiantDto);
        }

        else {
            User userDetails = convertToUserDto(user);
            authenticationResponse.setUserDetails(userDetails);
        }

        return authenticationResponse;
    }

    @Override
    public AuthenticationResponse refreshToken(RefreshTokenRequest refreshToken) {
        String userEmail = jwtServices.extractUsername(refreshToken.getRefreshToken());
        User user = userRepository.findByEmail(userEmail).orElseThrow(() -> new RuntimeException("User not found"));
        if(jwtServices.isTokenValid(refreshToken.getRefreshToken(), user)) {
            var jwt = jwtServices.generateToken(user);

            AuthenticationResponse authenticationResponse = new AuthenticationResponse();

            authenticationResponse.setAccessToken(jwt);
            authenticationResponse.setRefreshToken(refreshToken.getRefreshToken());
            return authenticationResponse;
        }
        return null;
    }

    @Override
    public HashMap<String, String> forgetPassword(String email) {
        return null;
    }

    @Override
    public HashMap<String, String> resetPassword(String passwordResetToken, String newPassword) {
        return null;
    }

    @Override
    public Client RegisterClient(Client client) {

        if (userRepository.findByEmail(client.getEmail()).isPresent()) {
            throw new IllegalArgumentException("un client avec cet email existe déja");
        }

        client.setIsActive(false);
        client.setPassword(passwordEncoder.encode(client.getPassword()));
        return clientRepository.save(client);
    }


    private User convertToUserDto(User user) {
        User dto = new User();
        dto.setId(user.getId());
        dto.setNom(user.getNom());
        dto.setPrenom(user.getPrenom());
        dto.setEmail(user.getEmail());
        dto.setPassword(user.getPassword());
        dto.setRole(user.getRole());
        dto.setTelephone(user.getTelephone());
        dto.setIsActive(user.getIsActive());
    return dto;
    }



    private Agent convertToAgentDto(Agent agent) {
        Agent dto = new Agent();
        dto.setId(agent.getId());
        dto.setNom(agent.getNom());
        dto.setPrenom(agent.getPrenom());
        dto.setEmail(agent.getEmail());
        dto.setPassword(agent.getPassword());
        dto.setRole(agent.getRole());
     dto.setTelephone(agent.getTelephone());
        dto.setMatricule(agent.getMatricule());
        dto.setAgence(agent.getAgence());
        dto.setIsActive(agent.getIsActive());

        return dto;
    }


    private Client convertToclientDto(Client client) {
        Client dto = new Client();
        dto.setId(client.getId());
        dto.setNom(client.getNom());
        dto.setPrenom(client.getPrenom());
        dto.setEmail(client.getEmail());
        dto.setPassword(client.getPassword());
        dto.setRole(client.getRole());
        dto.setAdresse(client.getAdresse());
        dto.setIsActive(client.getIsActive());
        dto.setNumeroPermis(client.getNumeroPermis());

        return dto;
    }
//    public ApiResponse changePassword(ChangePasswordRequest request) {
//        Optional<User> optionalUser = userRepository.findById(request.getUserId());
//
//        if (optionalUser.isEmpty()) {
//            return new ApiResponse("Utilisateur non trouvé.", false);
//        }
//
//        User user = optionalUser.get();
//
//        if (!passwordEncoder.matches(request.getOldPassword(), user.getPassword())) {
//            return new ApiResponse("L'ancien mot de passe est incorrect.", false);
//        }
//
//        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
//        userRepository.save(user);
//
//        return new ApiResponse("Mot de passe mis à jour avec succès.", true);
//    }

}
