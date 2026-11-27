package workout.app.exercisemap.exercise.controller;

import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import workout.app.exercisemap.exercise.service.ExerciseService;

@RestController 
@RequiredArgsConstructor 
public class ExerciseController {
    
    private final ExerciseService exerciseService;
}
