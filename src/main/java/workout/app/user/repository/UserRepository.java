package workout.app.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import workout.app.user.model.domain.User;

public interface UserRepository extends JpaRepository<User, Long> {
    
}
