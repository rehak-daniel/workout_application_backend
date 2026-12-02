package workout.app.workoutmap.workoutset.model.dto;

import java.math.BigDecimal;

import workout.app.shared.enums.SetSide;
import workout.app.shared.enums.SetType;

public record UpdateWorkoutSetRequestDto(
    Long exerciseId,
    SetType setType,
    SetSide side,
    BigDecimal weightKg,
    Integer reps,
    Integer durationSeconds,
    BigDecimal rpe
) {

}
