package workout.app.workoutmap.workoutset.model.dto;

import java.math.BigDecimal;
import java.time.Instant;

import workout.app.shared.enums.SetSide;
import workout.app.shared.enums.SetType;

public record WorkoutSetResponseDto(
    Long id,
    Long exerciseId,
    String exerciseName,
    Long replacedFromExerciseId,
    String replacedFromExerciseName,
    Integer setNumber,
    SetType setType,
    SetSide side,
    BigDecimal weightKg,
    Integer reps,
    Integer durationSeconds,
    BigDecimal rpe,
    Instant completedAt
) {

}
