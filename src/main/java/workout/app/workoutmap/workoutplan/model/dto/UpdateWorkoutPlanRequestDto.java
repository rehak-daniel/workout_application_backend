package workout.app.workoutmap.workoutplan.model.dto;

import java.util.List;

import jakarta.validation.Valid;
import workout.app.shared.enums.WorkoutEnvironment;

public record UpdateWorkoutPlanRequestDto(
    String name,
    String description,
    WorkoutEnvironment environment,
    Boolean template,
    @Valid List<WorkoutPlanExerciseInputDto> exercises
) {

}
