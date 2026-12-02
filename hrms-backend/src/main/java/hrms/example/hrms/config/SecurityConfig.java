package hrms.example.hrms.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import jakarta.servlet.http.HttpServletResponse;

import java.util.Arrays;
import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 1. Enable Global CORS configuration and Disable CSRF for API endpoints
            .cors(cors -> cors.configurationSource(corsConfigurationSource()))
            .csrf(csrf -> csrf.disable())
            
            // 2. Configure Endpoint Permissions
            .authorizeHttpRequests(auth -> auth
                // Whitelist public authentication endpoints (Captcha, Login, Register, aur ab Logout bhi)
                .requestMatchers("/api/auth/captcha", "/api/auth/login", "/api/auth/register", "/api/auth/logout").permitAll()
                // All other application routes require a valid authenticated session/token
                .anyRequest().authenticated()
            )
            
            // 3. Secure Logout Config Integration
            .logout(logout -> logout
                .logoutUrl("/api/auth/logout")               // Target endpoint routing setup
                .invalidateHttpSession(true)                 // Server runtime memory clean logic
                .clearAuthentication(true)                   // Security context identity flush
                .deleteCookies("JSESSIONID")                 // Tracking tracking cookie target deletion
                .logoutSuccessHandler((request, response, authentication) -> {
                    response.setStatus(HttpServletResponse.SC_OK); // Return safe 200 OK directly to Angular
                })
            )
            
            // 4. Session state management required for stateful Captcha token validation
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
            );

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        
        // Match this explicitly to your Angular application's origin
        configuration.setAllowedOrigins(List.of("http://localhost:4200"));
        
        // Allowed standard REST method types
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        
        // Comprehensive headers matching Angular's HttpClient signature requirements
        configuration.setAllowedHeaders(Arrays.asList(
            "Authorization", 
            "Cache-Control", 
            "Content-Type", 
            "Accept", 
            "X-Requested-With", 
            "Origin"
        ));
        
        // Allow the frontend to access specific custom backend headers (like JWT markers)
        configuration.setExposedHeaders(List.of("Authorization"));
        
        // Crucial: Permits passing session cookies (JSESSIONID) cross-origin
        configuration.setAllowCredentials(true);
        
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
