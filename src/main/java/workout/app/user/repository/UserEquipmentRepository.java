package workout.app.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.user.model.domain.UserEquipment;
import workout.app.user.model.domain.UserEquipment.UserEquipmentId;

public interface UserEquipmentRepository extends JpaRepository<UserEquipment, UserEquipmentId> {
    
}
