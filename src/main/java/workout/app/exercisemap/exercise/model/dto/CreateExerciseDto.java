package workout.app.exercisemap.exercise.model.dto;

import java.util.List;
import java.util.Set;

import workout.app.shared.enums.WorkoutEnvironment;

public record CreateExerciseDto(
    String name,
    String description,
    boolean unilateral,
    Long createdByUserId,
    Set<WorkoutEnvironment> environments,
    Set<Long> equipmentIds,
    List<ExerciseMuscleInputDto> muscles
) {

}
