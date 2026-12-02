package hrms.example.hrms.config;

import jakarta.servlet.http.HttpSession;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Component
public class CaptchaConfig {

    private final SecureRandom random = new SecureRandom();
    private static final String ALPHABET = "ABCDEFGHJKMNPQRSTUVWXYZabcdefghjkmnpqrstuvwxyz23456789";
    private static final String CAPTCHA_KEY = "CAPTCHA_TOKEN"; // Aligned with your AuthController
    private static final String SALT_KEY = "captcha_salt";
    private Font customFont;

    public CaptchaConfig() {
        try {
            // Load custom TrueType Font from resources path
            InputStream is = new ClassPathResource("fonts/MONOFONT.TTF").getInputStream();
            this.customFont = Font.createFont(Font.TRUETYPE_FONT, is).deriveFont(28f);
            GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
            ge.registerFont(customFont);
        } catch (Exception e) {
            // Fallback font system context if file reading encounters issues
            this.customFont = new Font("Monospaced", Font.BOLD, 28);
        }
    }

    private String generateReadableText(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(ALPHABET.charAt(random.nextInt(ALPHABET.length())));
        }
        return sb.toString();
    }

    private String generateSha256Hash(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 algorithm execution variant missing.", e);
        }
    }

    public Map<String, String> generateCustomCaptcha(HttpSession session) throws IOException {
        int width = 200;
        int height = 70;
        String captchaText = generateReadableText(6);
        
        // Generate a 10-char random string, then hash it via SHA-256
        String rawSalt = UUID.randomUUID().toString().substring(0, 10);
        String saltHash = generateSha256Hash(rawSalt);

        // Store standard configurations inside HTTP session cache pipelines
        session.setAttribute(CAPTCHA_KEY, captchaText);
        session.setAttribute(SALT_KEY, saltHash);

        // Create canvas image
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = image.createGraphics();
        
        // Enable Antialiasing for fonts and lines
        g2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 1. Background Fill (matching RGB 240, 248, 255)
        g2d.setColor(new Color(240, 248, 255));
        g2d.fillRect(0, 0, width, height);

        // 2. Add Noise Lines (10 iterations with transparency)
        for (int i = 0; i < 10; i++) {
            g2d.setColor(new Color(random.nextInt(81) + 100, random.nextInt(81) + 100, random.nextInt(81) + 100, 90));
            g2d.drawLine(random.nextInt(width), random.nextInt(height), random.nextInt(width), random.nextInt(height));
        }

        // 3. Add Noise Arcs (5 iterations with transparency)
        for (int i = 0; i < 5; i++) {
            g2d.setColor(new Color(random.nextInt(101) + 80, random.nextInt(101) + 80, random.nextInt(101) + 80, 80));
            g2d.drawArc(random.nextInt(width), random.nextInt(height), random.nextInt(41) + 20, random.nextInt(41) + 20, 0, 360);
        }

        // 4. Add Noise Dots (800 pixel noise map points)
        for (int i = 0; i < 800; i++) {
            g2d.setColor(new Color(random.nextInt(156) + 100, random.nextInt(156) + 100, random.nextInt(156) + 100, 100));
            g2d.fillRect(random.nextInt(width), random.nextInt(height), 1, 1);
        }

        // 5. Draw Rotated Text String (letter-by-letter rendering matrix)
        g2d.setFont(customFont);
        for (int i = 0; i < captchaText.length(); i++) {
            // Angle range: -25 to +25 degrees converted to radians
            double angleRad = Math.toRadians(random.nextInt(51) - 25);
            int x = 20 + i * 28 + (random.nextInt(7) - 3);
            int y = random.nextInt(16) + 45;

            g2d.setColor(new Color(random.nextInt(81), random.nextInt(81), random.nextInt(81)));

            g2d.translate(x, y);
            g2d.rotate(angleRad);
            g2d.drawString(String.valueOf(captchaText.charAt(i)), 0, 0);
            g2d.rotate(-angleRad);
            g2d.translate(-x, -y);
        }

        // 6. Sine Wavy Distortion Matrix Lines
        g2d.setColor(new Color(100, 100, 100));
        for (int x = 0; x < width; x += 2) {
            int y = (int) (10 * Math.sin(x / 15.0) + (height / 2.0));
            g2d.fillRect(x, y, 1, 1);
        }

        g2d.dispose();

        // Convert the structural image mapping coordinates into Data URL Base64 Payload String
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        javax.imageio.ImageIO.write(image, "png", baos);
        String base64Image = "data:image/png;base64," + Base64.getEncoder().encodeToString(baos.toByteArray());

        Map<String, String> responseData = new HashMap<>();
        responseData.put("image", base64Image);
        responseData.put("salt", saltHash);
        return responseData;
    }
}
