package ir.negahdar.heli.common.config;

import ir.negahdar.heli.model.User;
import ir.negahdar.heli.repository.UserRepository;
import java.util.List;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Loads a system user from the existing users table for authentication.
 * The granted authority is "ROLE_&lt;role&gt;" (e.g. ROLE_ADMIN), matching the
 * hasRole("ADMIN") checks in SecurityConfig. Inactive users (active=false)
 * cannot log in. A user whose password_hash is still NULL has no password
 * and cannot log in until AdminPasswordInitializer (or a password change)
 * sets one.
 */
@Service
public class DatabaseUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    public DatabaseUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPasswordHash() == null ? "" : user.getPasswordHash(),
                Boolean.TRUE.equals(user.getActive()),
                true,
                true,
                true,
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name())));
    }
}
