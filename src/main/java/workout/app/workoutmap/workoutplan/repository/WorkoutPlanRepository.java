package workout.app.workoutmap.workoutplan.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.shared.enums.WorkoutEnvironment;
import workout.app.workoutmap.workoutplan.model.domain.WorkoutPlan;

public interface WorkoutPlanRepository extends JpaRepository<WorkoutPlan, Long> {
    
    List<WorkoutPlan> findByUserIdOrderByUpdatedAtDesc(Long userId); 

    List<WorkoutPlan> findByUserIdAndTemplateOrderByNameAsc(Long userId, boolean template); 

    List<WorkoutPlan> findByUserIdAndEnvironment(Long userId, WorkoutEnvironment environment); 

    Optional<WorkoutPlan> findByIdAndUserId(Long id, Long userId);
}
