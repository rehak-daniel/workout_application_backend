package workout.app.workoutmap.workoutset.model.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import workout.app.shared.enums.SetSide;
import workout.app.shared.enums.SetType;

public record LogWorkoutSetRequestDto(
    @NotNull Long exerciseId,
    Long replacedFromExerciseId,
    @NotNull @Min(1) Integer setNumber,
    SetType setType,
    SetSide side,
    BigDecimal weightKg,
    Integer reps,
    Integer durationSeconds,
    BigDecimal rpe 
) {

}
