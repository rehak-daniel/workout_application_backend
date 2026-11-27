package workout.app.musclegroup.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.musclegroup.model.domain.MuscleGroup;

public interface MuscleGroupRepository extends JpaRepository<MuscleGroup, Long> {
    
}
