package workout.app.workoutmap.workoutplan.model.dto;

import java.time.Instant;
import java.util.List;

import workout.app.shared.enums.WorkoutEnvironment;

public record WorkoutPlanResponseDto(
    Long id,
    Long userId,
    String name,
    String description,
    WorkoutEnvironment environment,
    boolean template,
    Instant createdAt,
    Instant updatedAt,
    List<WorkoutPlanExerciseResponseDto> exercises
) {}
