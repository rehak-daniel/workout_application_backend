package workout.app.workoutmap.workoutplanexercise.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.workoutmap.workoutplanexercise.model.domain.WorkoutPlanExercise;

public interface WorkoutPlanExerciseRepository extends JpaRepository<WorkoutPlanExercise, Long> {
    
}
