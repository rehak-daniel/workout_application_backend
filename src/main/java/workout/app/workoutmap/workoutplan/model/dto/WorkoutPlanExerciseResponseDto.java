package workout.app.workoutmap.workoutplan.model.dto;

public record WorkoutPlanExerciseResponseDto(
    Long id,
    Long exerciseId,
    String exerciseName,
    boolean unilateral,
    Integer sortOrder,
    Integer targetSets,
    Integer targetReps,
    Integer restSeconds
) {

}
