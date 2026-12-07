package ir.negahdar.heli.model;

/**
 * Returned by GET /api/auth/me: who the current token belongs to, so the
 * frontend can show the logged-in user and their role without decoding
 * the JWT itself.
 */
public class CurrentUserResponse {

    private String username;
    private String fullName;
    private UserRole role;

    public CurrentUserResponse(String username, String fullName, UserRole role) {
        this.username = username;
        this.fullName = fullName;
        this.role = role;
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
