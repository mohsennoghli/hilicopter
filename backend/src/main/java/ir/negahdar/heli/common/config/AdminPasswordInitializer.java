package ir.negahdar.heli.common.config;

import ir.negahdar.heli.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Gives the seeded admin a first password. Flyway V3 seeds the user
 * "mohsennoghli" (role ADMIN) with password_hash NULL, and no new migration
 * is wanted for this — so on every backend startup this runner checks that
 * row: if password_hash is still NULL it stores the BCrypt hash of the
 * default admin password (app.auth.default-admin-password, "admin123" by
 * default). A password that is already set is NEVER overwritten here, so
 * changing the password after the first login is permanent.
 *
 * SECURITY: "admin123" is a well-known default. Change it right after the
 * first login (POST /api/auth/change-password) and set a real JWT secret
 * via the APP_JWT_SECRET environment variable before any shared install.
 */
@Component
public class AdminPasswordInitializer implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(AdminPasswordInitializer.class);
    private static final String SEEDED_ADMIN_USERNAME = "mohsennoghli";

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final String defaultAdminPassword;

    public AdminPasswordInitializer(UserRepository userRepository,
                                    PasswordEncoder passwordEncoder,
                                    @Value("${app.auth.default-admin-password:admin123}") String defaultAdminPassword) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.defaultAdminPassword = defaultAdminPassword;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        userRepository.findByUsername(SEEDED_ADMIN_USERNAME).ifPresent(admin -> {
            if (admin.getPasswordHash() == null) {
                admin.setPasswordHash(passwordEncoder.encode(defaultAdminPassword));
                userRepository.save(admin);
                log.warn("Seeded admin '{}' had no password; the default password from "
                        + "app.auth.default-admin-password was set. Change it after the first login "
                        + "(POST /api/auth/change-password).", SEEDED_ADMIN_USERNAME);
            }
        });
    }
}
