package workout.app.exercisemap.exercise.model.dto;

import workout.app.shared.enums.MuscleRole;

public record ExerciseMuscleResponseDto(
    Long muscleGroupId,
    String muscleCode,
    String muscleName,
    MuscleRole role,
    Integer contributionPct
) {}
