package workout.app.exercisemap.exercise.model.dto;

import java.util.Set;
import java.util.List;
import workout.app.shared.enums.WorkoutEnvironment;

public record ExerciseResponseDto(
    Long id,
    String name,
    String description,
    boolean custom,
    boolean unilateral,
    Set<WorkoutEnvironment> environments,
    Set<String> equipmentCodes,
    List<ExerciseMuscleResponseDto> muscles
) {}
