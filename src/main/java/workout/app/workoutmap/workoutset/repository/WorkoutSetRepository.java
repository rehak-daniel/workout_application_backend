package workout.app.workoutmap.workoutset.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.workoutmap.workoutset.model.domain.WorkoutSet;

import java.util.List;

public interface WorkoutSetRepository extends JpaRepository<WorkoutSet, Long> {
     List<WorkoutSet> findByWorkoutSessionIdOrderBySetNumberAsc(Long workoutSessionId); 
    List<WorkoutSet> findByWorkoutSessionIdAndExerciseIdOrderBySetNumberAsc( 
        Long workoutSessionId, 
        Long exerciseId 
    ); 
    List<WorkoutSet> findByExerciseIdOrderByCompletedAtAsc(Long exerciseId);
}
