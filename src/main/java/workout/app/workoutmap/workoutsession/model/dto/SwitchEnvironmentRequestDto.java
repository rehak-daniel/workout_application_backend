package workout.app.workoutmap.workoutsession.model.dto;

import jakarta.validation.constraints.NotNull;
import workout.app.shared.enums.WorkoutEnvironment;

public record SwitchEnvironmentRequestDto(
    @NotNull WorkoutEnvironment newEnvironment
) {

}
