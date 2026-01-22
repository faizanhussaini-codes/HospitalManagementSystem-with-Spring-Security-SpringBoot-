package com.example.HospitalManagementSystem.controller;

import com.example.HospitalManagementSystem.dto.LoginRequest;
import com.example.HospitalManagementSystem.dto.LoginResponse;
import com.example.HospitalManagementSystem.dto.RegisterRequest;
import com.example.HospitalManagementSystem.dto.UserDto;
import com.example.HospitalManagementSystem.entity.User;
import com.example.HospitalManagementSystem.security.HospitalUserDetails;
import com.example.HospitalManagementSystem.security.jwt.JwtUtil;
import com.example.HospitalManagementSystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth/")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserService userService;


    @PostMapping("/register")
    public ResponseEntity<UserDto> registerUser(@RequestBody RegisterRequest request){
        User user = userService.registerUser(request);
        UserDto userDto = new UserDto(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getPhone(),
                user.getRole().getRoleName(),
                user.getStatus()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(userDto);
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(
            @RequestBody LoginRequest loginRequest) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        // Generate JWT
        String token = jwtUtil.generateToken(authentication);

        HospitalUserDetails userDetails =
                (HospitalUserDetails) authentication.getPrincipal();

        //  Extract single role as String
        String role = userDetails.getAuthorities()
                .iterator()
                .next()
                .getAuthority(); // e.g. ROLE_ADMIN


        LoginResponse response = new LoginResponse(
                token,
                userDetails.getUsername(),
                role
        );

        return ResponseEntity.ok(response);
    }
}



