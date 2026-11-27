package workout.app.workoutmap.workoutset.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.workoutmap.workoutset.model.domain.WorkoutSet;

public interface WorkoutSetRepository extends JpaRepository<WorkoutSet, Long> {

}
