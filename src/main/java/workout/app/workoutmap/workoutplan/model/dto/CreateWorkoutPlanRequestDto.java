package workout.app.workoutmap.workoutplan.model.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import workout.app.shared.enums.WorkoutEnvironment;

public record CreateWorkoutPlanRequestDto(
    @NotNull Long userId,
    @NotBlank String name,
    String description,
    WorkoutEnvironment environment,
    boolean template,
    @Valid List<WorkoutPlanExerciseInputDto> exercises
) {

}
