package com.alura.forohub.user;

import com.alura.forohub.infra.security.TokenService;
import com.alura.forohub.user.dto.AuthRequestDTO;
import com.alura.forohub.user.dto.AuthResponseDTO;
import com.alura.forohub.user.dto.UserRequestDTO;
import com.alura.forohub.user.dto.UserResponseDTO;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody @Valid AuthRequestDTO request) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(
                request.username(), request.password());

        Authentication authentication = authenticationManager.authenticate(authenticationToken);
        var user = (User) authentication.getPrincipal();

        var token = tokenService.generateToken(user);

        return ResponseEntity.ok(new AuthResponseDTO(
                token,
                user.getId(),
                user.getUsername(),
                user.getRole().name()
        ));
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(
            @RequestBody @Valid UserRequestDTO request,
            UriComponentsBuilder uriBuilder) {

        if (userRepository.existsByUsername(request.username())) {
            return ResponseEntity.badRequest().build();
        }
        if (userRepository.existsByEmail(request.email())) {
            return ResponseEntity.badRequest().build();
        }

        User user = new User();
        user.setUsername(request.username());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(UserRole.USER);

        User savedUser = userRepository.save(user);

        URI location = uriBuilder.path("/users/{id}")
                .buildAndExpand(savedUser.getId())
                .toUri();

        return ResponseEntity.created(location).body(new UserResponseDTO(savedUser));
    }
}
