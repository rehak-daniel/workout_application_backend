package workout.app.exercisemap.exercise.controller;

import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import workout.app.exercisemap.exercise.model.dto.CreateExerciseDto;
import workout.app.exercisemap.exercise.model.dto.ExerciseResponseDto;
import workout.app.exercisemap.exercise.service.ExerciseService;
import workout.app.shared.constant.EndpointPath;
import workout.app.shared.enums.WorkoutEnvironment;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
@RequiredArgsConstructor 
public class ExerciseController {
    
    private final ExerciseService exerciseService;

    @GetMapping(EndpointPath.Exercise.BASE)
    public ResponseEntity<List<ExerciseResponseDto>> getAll(
        @RequestParam(required = false) WorkoutEnvironment environment,
        @RequestParam(required = false) Long equipmentId,
        @RequestParam(required = false) Long muscleGroupId
    ) {
        return ResponseEntity.ok(exerciseService.getExercises(environment, equipmentId, muscleGroupId));
    }

    @GetMapping(EndpointPath.Exercise.BY_ID)
    public ResponseEntity<ExerciseResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(exerciseService.getById(id));
    }

    @PostMapping(EndpointPath.Exercise.BASE)
    public ResponseEntity<ExerciseResponseDto> create(@Valid @RequestBody CreateExerciseDto createExerciseDto) {
        ExerciseResponseDto exerciseDto = exerciseService.createCustomExercise(createExerciseDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(exerciseDto);
    }
    
    
}
