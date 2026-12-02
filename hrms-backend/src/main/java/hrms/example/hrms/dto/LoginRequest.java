package hrms.example.hrms.dto;

public class LoginRequest {
    
    private String email; // Accepts username or email
    private String password;
    private String captchaCode;

    // Identity Getters and Setters
    public String getEmail() { 
        return email; 
    }
    
    public void setEmail(String email) { 
        this.email = email; 
    }

    // Password Getters and Setters
    public String getPassword() { 
        return password; 
    }
    
    public void setPassword(String password) { 
        this.password = password; 
    }

    // Captcha Code Getters and Setters
    public String getCaptchaCode() { 
        return captchaCode; 
    }
    
    public void setCaptchaCode(String captchaCode) { 
        this.captchaCode = captchaCode; 
    }
}
