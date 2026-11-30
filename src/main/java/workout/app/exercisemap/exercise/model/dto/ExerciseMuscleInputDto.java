package workout.app.exercisemap.exercise.model.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import workout.app.shared.enums.MuscleRole;

public record ExerciseMuscleInputDto(
    @NotNull Long muscleGroupId,
    @NotNull MuscleRole role,
    @NotNull @Min(1) @Max(100) Integer contributionPct
) {}
