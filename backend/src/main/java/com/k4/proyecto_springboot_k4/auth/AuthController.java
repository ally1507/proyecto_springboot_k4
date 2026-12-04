package com.k4.proyecto_springboot_k4.auth;

import com.k4.proyecto_springboot_k4.config.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final JwtService jwtService;

    //http://localhost:8080/auth/login?username=admin&password=1234
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password){
        if(username.equals("admin") && password.equals("1234")){
            return jwtService.generateToken(username);
        }
        throw new RuntimeException("Credenciales invalidas!");
    }
}