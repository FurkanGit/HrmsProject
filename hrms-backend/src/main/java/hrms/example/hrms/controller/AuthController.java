package hrms.example.hrms.controller;

import hrms.example.hrms.dto.LoginRequest;
import hrms.example.hrms.dto.LoginResponse;
import hrms.example.hrms.model.User;
import hrms.example.hrms.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest, HttpServletRequest request) {
        
        // 1. Fetch target token strings from the current request session layer
        String sessionCaptcha = (String) request.getSession().getAttribute("CAPTCHA_TOKEN");
        
        // 2. Validate CAPTCHA submission before touching the database
        if (sessionCaptcha == null || !sessionCaptcha.equalsIgnoreCase(loginRequest.getCaptchaCode())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Invalid or expired CAPTCHA code.");
        }
        
        // 3. Clear token immediately after verification to prevent replay attacks
        request.getSession().removeAttribute("CAPTCHA_TOKEN");

        // 4. Proceed to existing AuthService database calls
        Optional<User> authenticatedUser = authService.authenticate(
                loginRequest.getEmail(), 
                loginRequest.getPassword()
        );

        if (authenticatedUser.isPresent()) {
            User user = authenticatedUser.get();
            LoginResponse response = new LoginResponse(
                    "Login successful!",
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getStatus()
            );
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid credentials or account is currently inactive.");
        }
    }

    // 💡 Added Secure Logout Endpoint Execution Block
    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        // Active server http session fetch karein (bina naya session banaye)
        HttpSession session = request.getSession(false);
        
        if (session != null) {
            // Server JVM memory memory se authentication token state aur CAPTCHA metadata complete clear karein
            session.invalidate(); 
        }

        // Return a structured JSON response safely map to Angular frontend types
        Map<String, String> response = new HashMap<>();
        response.put("message", "Logout completed successfully.");
        
        return ResponseEntity.ok(response);
    }
}
