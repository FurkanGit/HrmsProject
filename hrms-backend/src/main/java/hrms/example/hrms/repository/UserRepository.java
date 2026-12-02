package hrms.example.hrms.repository;

import hrms.example.hrms.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    
    // Added to resolve the AuthService compilation error
    Optional<User> findByEmailOrUsername(String email, String username);
}
