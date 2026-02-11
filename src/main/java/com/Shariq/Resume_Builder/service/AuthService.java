package com.Shariq.Resume_Builder.service;

import com.Shariq.Resume_Builder.documents.User;
import com.Shariq.Resume_Builder.dto.AuthResponse;
import com.Shariq.Resume_Builder.dto.RegisterRequest;
import com.Shariq.Resume_Builder.exception.ResourceExistsException;
import com.Shariq.Resume_Builder.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {
    private final UserRepository userRepository;
    public AuthResponse register(RegisterRequest request) {
        log.info("Inside AuthService:register() {} ", request);
        if(userRepository.existsByEmail(request.getEmail())) {
            throw new ResourceExistsException("Email already exists");
        }
        User newUser=toDocument(request);
        userRepository.save(newUser);

       sendVerficationEmail(newUser);

return toResponse(newUser);
    }
    private AuthResponse toResponse(User newUser) {
        try{

        }catch(Exception e){
            throw new RuntimeException("Failed to send email:" +e.getMessage());
        }

        return AuthResponse.builder()
                .id(newUser.getId())
                .name(newUser.getName())
                .email(newUser.getEmail())
                .profileImageUrl(newUser.getProfileImageUrl())
                .emailVerified(newUser.isEmailVerified())
                .subscriptionPlan(newUser.getSubscriptionPlan())
                .createdAt(newUser.getCreatedAt())
                .updatedAt(newUser.getUpdatedAt())
                .build();
    }
private User toDocument(RegisterRequest request) {
   return User.builder()
            .name(request.getName())
            .email(request.getEmail())
            .password(request.getPassword())
            .profileImageUrl(request.getProfileImageUrl())
            .subscriptionPlan("Basic")
            .emailVerified(false)
            .verificationToken(UUID.randomUUID().toString())
            .verificationExpires(LocalDateTime.now().plusHours(24))
            .build();
}
}
