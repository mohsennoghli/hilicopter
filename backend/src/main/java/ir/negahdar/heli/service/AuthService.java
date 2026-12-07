package ir.negahdar.heli.service;

import ir.negahdar.heli.model.ChangePasswordRequest;
import ir.negahdar.heli.model.CurrentUserResponse;
import ir.negahdar.heli.model.LoginRequest;
import ir.negahdar.heli.model.LoginResponse;

public interface AuthService {

    /**
     * Checks the username/password against the users table and returns a
     * JWT plus the user's identity. Throws
     * org.springframework.security.authentication.BadCredentialsException
     * on a wrong username/password (mapped to 401 by the controller) and
     * DisabledException for an inactive user.
     */
    LoginResponse login(LoginRequest request);

    /** Identity of the currently authenticated user (from the JWT). */
    CurrentUserResponse currentUser(String username);

    /**
     * Changes the logged-in user's own password. Throws
     * IllegalArgumentException when the current password does not match.
     */
    void changePassword(String username, ChangePasswordRequest request);
}
