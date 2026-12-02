package workout.app.workoutmap.workoutplan.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record WorkoutPlanExerciseInputDto(
    @NotNull Long exerciseId,
    @NotNull @Min(1) Integer sortOrder,
    @Min(1) Integer targetSets,
    @Min(1) Integer targetReps,
    @Min(0) Integer restSeconds
) {

}
