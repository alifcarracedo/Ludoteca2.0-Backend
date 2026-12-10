package com.ccsw.ludoteca_2_backend.auth;

import com.ccsw.ludoteca_2_backend.security.CustomUserDetailsService;
import com.ccsw.ludoteca_2_backend.security.JwtService;
import com.ccsw.ludoteca_2_backend.user.UserRepository;
import com.ccsw.ludoteca_2_backend.user.model.User;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final CustomUserDetailsService customUserDetailsService;

    public AuthController(
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            UserRepository userRepository,
            CustomUserDetailsService customUserDetailsService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.customUserDetailsService = customUserDetailsService;
    }

    @PostMapping("/login")
    public AuthResponseDto login(
            @RequestBody AuthRequestDto request) {

        System.out.println("ENTRA LOGIN");
        System.out.println("USER: " + request.getUsername());

        System.out.println(
                userRepository.findByUsername("admin")
        );

        try {

            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            request.getUsername(),
                            request.getPassword()
                    )
            );

            System.out.println("AUTENTICADO");

        } catch (Exception e) {

            System.out.println("ERROR LOGIN");
            e.printStackTrace();

            throw e;
        }

        User user = userRepository
                .findByUsername(request.getUsername())
                .orElseThrow();

        UserDetails userDetails =
                customUserDetailsService
                        .loadUserByUsername(
                                request.getUsername());

        String token =
                jwtService.generateToken(userDetails);

        return new AuthResponseDto(
                token,
                user.getRole().getName(),
                user.getUsername()
        );
    }
}