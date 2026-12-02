package workout.app.workoutmap.workoutsession.model.dto;

import java.time.Instant;
import java.util.List;

import workout.app.shared.enums.WorkoutEnvironment;
import workout.app.workoutmap.workoutset.model.dto.WorkoutSetResponseDto;

public record WorkoutSessionResponseDto(
    Long id,
    Long userId,
    Long workoutPlanId,
    String workoutPlanName,
    WorkoutEnvironment environment,
    Instant startedAt,
    Instant completedAt,
    String notes,
    List<WorkoutSetResponseDto> sets
) {

}
