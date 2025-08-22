package com.mansi.elearn.auth;

import com.mansi.elearn.config.JwtUtil;
import com.mansi.elearn.user.Role;
import com.mansi.elearn.user.User;
import com.mansi.elearn.user.UserRepo;
import org.springframework.http.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;
@CrossOrigin(origins = "http://localhost:3031")
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepo userRepo;
    private final PasswordEncoder encoder;
    private final JwtUtil jwt;

    public AuthController(UserRepo userRepo, PasswordEncoder encoder, JwtUtil jwt) {
        this.userRepo = userRepo;
        this.encoder = encoder;
        this.jwt = jwt;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest r){
        if (userRepo.findByEmail(r.getEmail()).isPresent())
            return ResponseEntity.status(409).body("Email exists");

        Role role = Role.valueOf("ROLE_" + r.getRole().toUpperCase());

        User u = new User();
        u.setEmail(r.getEmail());
        u.setFullName(r.getFullName());
        u.setPassword(encoder.encode(r.getPassword()));
        u.setRoles(new HashSet<>(Collections.singletonList(role)));
        userRepo.save(u);

        String token = jwt.generateToken(u.getEmail());
        return ResponseEntity.ok(new AuthResponse(
                token, u.getFullName(), u.getEmail(), u.getRoles().stream().map(Enum::name).toList()
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest r){
        User u = userRepo.findByEmail(r.getEmail())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Bad creds"));

        if (!encoder.matches(r.getPassword(), u.getPassword()))
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Bad creds");

        String token = jwt.generateToken(u.getEmail());
        return ResponseEntity.ok(new AuthResponse(
                token, u.getFullName(), u.getEmail(), u.getRoles().stream().map(Enum::name).toList()
        ));
    }
}
