package workout.app.musclegroup.model.dto;

public record GetAllMuscleGroupDto(
    Long id,
    String code,
    String name,
    String bodyRegion
) {

}
