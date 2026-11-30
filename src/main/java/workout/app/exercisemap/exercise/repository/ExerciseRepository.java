package workout.app.exercisemap.exercise.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.exercisemap.exercise.model.domain.Exercise;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
    
    List<Exercise> findByNameContainingIgnoreCase(String name);

    List<Exercise> findByCreatedByUserId(Long userId);

    List<Exercise> findByCustomFalseOrCreatedByUserId(Long userId);
}
