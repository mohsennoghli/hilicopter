package ir.negahdar.heli.model;

/**
 * Returned by POST /api/auth/login on success: the JWT the frontend stores
 * (localStorage) and sends as "Authorization: Bearer &lt;token&gt;", plus the
 * logged-in user's identity and role for the UI (top bar, role display).
 */
public class LoginResponse {

    private String token;
    private String username;
    private String fullName;
    private UserRole role;

    public LoginResponse(String token, String username, String fullName, UserRole role) {
        this.token = token;
        this.username = username;
        this.fullName = fullName;
        this.role = role;
    }

    public String getToken() {
        return token;
    }

    public String getUsername() {
        return username;
    }

    public String getFullName() {
        return fullName;
    }

    public UserRole getRole() {
        return role;
    }
}
