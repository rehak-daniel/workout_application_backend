package workout.app.equipment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.equipment.model.domain.Equipment;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
    
}
