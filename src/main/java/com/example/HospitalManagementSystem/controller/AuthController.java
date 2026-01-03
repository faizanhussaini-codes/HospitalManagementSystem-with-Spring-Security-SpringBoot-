package com.example.HospitalManagementSystem.controller;

import com.example.HospitalManagementSystem.dto.LoginRequest;
import com.example.HospitalManagementSystem.dto.LoginResponse;
import com.example.HospitalManagementSystem.dto.RegisterRequest;
import com.example.HospitalManagementSystem.dto.UserDto;
import com.example.HospitalManagementSystem.entity.User;
import com.example.HospitalManagementSystem.security.jwt.JwtUtil;
import com.example.HospitalManagementSystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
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

    @PreAuthorize("hasRole('ADMIN')")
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

//    @PostMapping("/login")
//    public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginRequest loginRequest){
//        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));
//        String token = jwtUtil.generateToken(loginRequest.getUsername());
//        User user = userService.getUserByUsername(loginRequest.getUsername());
//        String role = user.getRole().getRoleName();
//        LoginResponse response = new LoginResponse(token ,user.getUsername(), role);
//        return ResponseEntity.ok(response);
//    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginRequest loginRequest) {

        // 1️⃣ Authenticate username & password
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        // 2️⃣ Load user from DB
        User user = userService.getUserByUsername(loginRequest.getUsername());

        // 3️⃣ Generate JWT with ROLE included 🔥
        String token = jwtUtil.generateToken(
                user.getUsername(),
                user.getRole().getRoleName()
        );

        // 4️⃣ Response
        LoginResponse response = new LoginResponse(
                token,
                user.getUsername(),
                user.getRole().getRoleName()
        );

        return ResponseEntity.ok(response);
    }

}


















//@PostMapping("/register")
//public ResponseEntity<User> registerUser(@RequestBody RegisterRequest request){
//    User created = userService.addUser(user , roleId);
//    return ResponseEntity.status(HttpStatus.CREATED).body(created);
//}
//
//@PostMapping("/login")
//public ResponseEntity<?> loginUser(@RequestBody LoginRequest request){
//    authenticationManager.authenticate(
//            new UsernamePasswordAuthenticationToken(
//                    request.getUsername(),
//                    request.getPassword()
//            ));
//
//    String token = jwtUtil.generateToken(request.getUsername());
//    return ResponseEntity.ok(token);
//}