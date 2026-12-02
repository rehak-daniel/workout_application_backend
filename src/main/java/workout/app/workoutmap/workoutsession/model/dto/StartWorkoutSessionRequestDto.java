package workout.app.workoutmap.workoutsession.model.dto;

import jakarta.validation.constraints.NotNull;
import workout.app.shared.enums.WorkoutEnvironment;

public record StartWorkoutSessionRequestDto(
    @NotNull Long userId,
    Long workoutPlanId,
    @NotNull WorkoutEnvironment environment,
    String notes
) {
}
