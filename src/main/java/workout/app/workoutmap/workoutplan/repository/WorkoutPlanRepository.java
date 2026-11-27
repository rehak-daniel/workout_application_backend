package workout.app.workoutmap.workoutplan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.workoutmap.workoutplan.model.domain.WorkoutPlan;

public interface WorkoutPlanRepository extends JpaRepository<WorkoutPlan, Long> {
    
}
