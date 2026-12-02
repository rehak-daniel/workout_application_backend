package workout.app.workoutmap.workoutplanexercise.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.workoutmap.workoutplanexercise.model.domain.WorkoutPlanExercise;

import java.util.List;

public interface WorkoutPlanExerciseRepository extends JpaRepository<WorkoutPlanExercise, Long> {
    List<WorkoutPlanExercise> findByWorkoutPlanIdOrderBySortOrderAsc(Long workoutPlanId); 
    void deleteByWorkoutPlanId(Long workoutPlanId);
}
