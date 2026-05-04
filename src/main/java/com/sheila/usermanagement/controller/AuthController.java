package com.sheila.usermanagement.controller;

import com.sheila.usermanagement.dto.AuthResponse;
import com.sheila.usermanagement.model.AppUsers;
import com.sheila.usermanagement.repo.AppUserRepo;
import com.sheila.usermanagement.service.AppUserService;
import com.sheila.usermanagement.service.JWTService;
import com.sheila.usermanagement.utils.enums.ResponseType;
import com.sheila.usermanagement.utils.responses.CustomResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final  AppUserRepo userRepository;
    private final  PasswordEncoder encoder;
    private final JWTService jwtUtils ;
    private final AppUserService appUserService;

    public AuthController(AuthenticationManager authenticationManager,
                          AppUserRepo userRepository,
                          PasswordEncoder encoder,
                          JWTService jwtUtils,
                          AppUserService appUserService) {

        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.encoder = encoder;
        this.jwtUtils = jwtUtils;
        this.appUserService = appUserService;
    }



    @PostMapping("/signin")
    public CustomResponse authenticateUser(@RequestBody AppUsers user) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword()
                )
        );
        UserDetails userDetails = (UserDetails) authentication.getPrincipal();

        String accessToken = jwtUtils.generateToken(userDetails.getUsername());

        AuthResponse tokenResponse = new AuthResponse(accessToken);

        return CustomResponse.builder()
                .payLoad(tokenResponse)
                .responseType(ResponseType.SUCCESS)
                .message("Sign in successfully")
                .build();
    }

    @PostMapping("/signup")
    public CustomResponse registerUser(@RequestBody AppUsers user) {

        AppUsers newUser = appUserService.addNewAppUser(user);

        return CustomResponse.builder()
                .payLoad(newUser)
                .responseType(ResponseType.SUCCESS)
                .message("User added successfully")
                .build();

    }
}
