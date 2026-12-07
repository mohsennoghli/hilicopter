package ir.negahdar.heli.controller;

import ir.negahdar.heli.model.ChangePasswordRequest;
import ir.negahdar.heli.model.CurrentUserResponse;
import ir.negahdar.heli.model.LoginRequest;
import ir.negahdar.heli.model.LoginResponse;
import ir.negahdar.heli.service.AuthService;
import jakarta.validation.Valid;
import java.security.Principal;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Authentication endpoints (Milestone 2). Only POST /api/auth/login is
 * public; /me and /change-password need a valid JWT (see SecurityConfig).
 * A wrong username or password answers 401 with a generic message — the
 * response never says whether the username or the password was wrong.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @GetMapping("/me")
    public CurrentUserResponse me(Principal principal) {
        return authService.currentUser(principal.getName());
    }

    @PostMapping("/change-password")
    public ResponseEntity<Void> changePassword(Principal principal,
                                               @Valid @RequestBody ChangePasswordRequest request) {
        authService.changePassword(principal.getName(), request);
        return ResponseEntity.noContent().build();
    }

    @ExceptionHandler({BadCredentialsException.class, DisabledException.class})
    public ResponseEntity<ErrorBody> handleBadCredentials(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ErrorBody("Invalid username or password"));
    }

    /** Minimal error body for the login 401, matching the frontend's expectation of a "message" field. */
    public record ErrorBody(String message) {
    }
}
