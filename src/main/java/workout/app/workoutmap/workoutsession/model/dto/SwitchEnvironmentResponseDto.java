package workout.app.workoutmap.workoutsession.model.dto;

import workout.app.shared.enums.WorkoutEnvironment;
import java.util.List;

public record SwitchEnvironmentResponseDto(
    Long sessionId,
    WorkoutEnvironment previousEnvironment,
    WorkoutEnvironment currentEnvironment,
    List<ExerciseSubstitutionSuggestionDto> exerciseSuggestions
) {

}
