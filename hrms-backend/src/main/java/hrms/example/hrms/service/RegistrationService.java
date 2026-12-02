package hrms.example.hrms.service;

import hrms.example.hrms.dto.RegistrationRequest;
import hrms.example.hrms.dto.RegistrationResponse;
import hrms.example.hrms.model.User;
import hrms.example.hrms.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCrypt; // <-- Static BCrypt import

@Service
public class RegistrationService {

    @Autowired
    private UserRepository userRepository;

    public RegistrationResponse registerUser(RegistrationRequest request) {
        // 1. Captcha validation verification boundary 
        if (!validateCaptcha(request.getCaptchaCode())) {
            return new RegistrationResponse(false, "Invalid Captcha verification code.");
        }

        // 2. Prevent duplication check
        if (userRepository.existsByUsername(request.getUsername())) {
            return new RegistrationResponse(false, "Username is already taken!");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            return new RegistrationResponse(false, "Email is already registered!");
        }

        // 3. Map Request DTO to your User Model entity
        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        
        // 💡 STATIC BCRYPT SE PASSWORD ENCRYPT KARKE SAVE KAREIN
        String hashedPassword = BCrypt.hashpw(request.getPassword(), BCrypt.gensalt());
        user.setPassword(hashedPassword); 
        
        user.setPhone(request.getPhone());
        user.setDesignation(request.getDesignation());
        user.setStatus("Active"); // Matches your default database fallback state

        userRepository.save(user);
        return new RegistrationResponse(true, "User registered successfully!");
    }

    private boolean validateCaptcha(String captchaCode) {
        return captchaCode != null && !captchaCode.trim().isEmpty();
    }
}
