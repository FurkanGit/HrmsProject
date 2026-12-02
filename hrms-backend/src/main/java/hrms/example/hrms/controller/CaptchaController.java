package hrms.example.hrms.controller;

import hrms.example.hrms.config.CaptchaConfig;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class CaptchaController {

    private final CaptchaConfig CaptchaConfig;

    // Inject our new Custom Captcha Component Utility
    public CaptchaController(CaptchaConfig CaptchaConfig) {
        this.CaptchaConfig = CaptchaConfig;
    }

    @GetMapping("/captcha")
    public ResponseEntity<Map<String, String>> getCaptcha(HttpServletRequest request) throws IOException {
        // Generate the custom CAPTCHA map containing Base64 layout properties
        Map<String, String> captchaData = CaptchaConfig.generateCustomCaptcha(request.getSession());
        
        // Return JSON Map (image reference URL, cryptographic salt hash payload)
        return ResponseEntity.ok(captchaData);
    }
}
