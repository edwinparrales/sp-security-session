package co.epvtecnologia.bloge.config;

import co.epvtecnologia.bloge.entity.User;
import co.epvtecnologia.bloge.repository.UserRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init() {

        if (userRepository.findByUsername("admin").isEmpty()) {

            User admin = new co.epvtecnologia.bloge.entity.User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole("ROLE_ADMIN");
            admin.setEnabled(true);

             userRepository.save(admin);

            System.out.println("✅ Usuario ADMIN creado");
        }
    }
}
