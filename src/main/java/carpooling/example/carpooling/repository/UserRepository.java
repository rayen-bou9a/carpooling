package carpooling.example.carpooling.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import carpooling.example.carpooling.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
}
