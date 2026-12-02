package workout.app.workoutmap.workoutsession.model.dto;

public record ExerciseSubstitutionSuggestionDto(
    Long originalExerciseId,
    String originalExerciseName,
    boolean compatibleWithNewEnvironment,
    Long suggestedAlternativeId,
    String suggestedAlternativeName,
    Integer matchScore
) {

}
