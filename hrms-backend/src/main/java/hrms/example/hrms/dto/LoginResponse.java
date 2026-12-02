package hrms.example.hrms.dto;

public class LoginResponse {
    private String message;
    private Long userId;
    private String username;
    private String email;
    private String status;

    public LoginResponse(String message, Long userId, String username, String email, String status) {
        this.message = message;
        this.userId = userId;
        this.username = username;
        this.email = email;
        this.status = status;
    }

    public String getMessage() { return message; }
    public Long getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getStatus() { return status; }
}
