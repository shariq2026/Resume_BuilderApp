package com.Shariq.Resume_Builder.controller;

import com.Shariq.Resume_Builder.dto.AuthResponse;
import com.Shariq.Resume_Builder.dto.RegisterRequest;
import com.Shariq.Resume_Builder.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {

            AuthResponse response = authService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR);

        }

    }
