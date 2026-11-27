package workout.app.exercisemap.exercise.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.exercisemap.exercise.model.domain.Exercise;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
    
}
