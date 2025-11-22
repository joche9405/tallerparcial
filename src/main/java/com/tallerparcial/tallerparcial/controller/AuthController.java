package com.tallerparcial.tallerparcial.controller;

import com.tallerparcial.tallerparcial.dto.LoginRequest;
import com.tallerparcial.tallerparcial.service.JwtService;
import com.tallerparcial.tallerparcial.service.UserDetailsServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsServiceImpl userDetailsService;
    private final JwtService jwtService;

    public AuthController(AuthenticationManager authenticationManager, 
                          UserDetailsServiceImpl userDetailsService, 
                          JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
    }

  
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginRequest request) {


        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.correoElectronico(),
                        request.contraseña()
                )
        );

        final UserDetails userDetails = userDetailsService.loadUserByUsername(request.correoElectronico());
        
        final String jwtToken = jwtService.generateToken(userDetails);
        
        return ResponseEntity.ok(Map.of("token", jwtToken));
    }
}
