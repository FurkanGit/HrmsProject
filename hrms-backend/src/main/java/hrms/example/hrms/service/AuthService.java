package hrms.example.hrms.service;

import hrms.example.hrms.model.User;
import hrms.example.hrms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCrypt;
import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    public Optional<User> authenticate(String email, String rawPassword) {
        System.out.println("[DEBUG LOG] Looking up user with email: " + email);
        
        // Lookup step
        Optional<User> userOptional = userRepository.findByEmailOrUsername(email, email);

        if (!userOptional.isPresent()) {
            System.out.println("[DEBUG LOG] FAILURE: User object not found in database for email: " + email);
            return Optional.empty();
        }

        User user = userOptional.get();
        System.out.println("[DEBUG LOG] User record found! Status in DB: " + user.getStatus());
        System.out.println("[DEBUG LOG] Hashed Password in DB: " + user.getPassword());

        // Password matching step
        boolean passwordMatches = BCrypt.checkpw(rawPassword, user.getPassword());
        System.out.println("[DEBUG LOG] BCrypt Match Result: " + passwordMatches);

        // Account status step
        boolean isActive = "Active".equalsIgnoreCase(user.getStatus());
        System.out.println("[DEBUG LOG] Account Active Status Result: " + isActive);

        if (passwordMatches && isActive) {
            System.out.println("[DEBUG LOG] SUCCESS: Authentication matched successfully.");
            return Optional.of(user);
        }

        System.out.println("[DEBUG LOG] FAILURE: Password mismatch or account inactive.");
        return Optional.empty();
    }
}
