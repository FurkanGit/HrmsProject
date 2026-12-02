package hrms.example.hrms.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**") // Poore application ke saare endpoints par apply hoga
                .allowedOrigins("http://localhost:4000") // Angular server ka URL
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Saare HTTP methods allow karein
                .allowedHeaders("*") // Saare custom/standard headers allow karein
                .allowCredentials(true); // Agar authentication tags ya cookies bhejna ho toh
    }
}
