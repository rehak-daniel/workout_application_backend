package workout.app.exercisemap.exercise.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import workout.app.exercisemap.exercise.repository.ExerciseRepository;

@Service 
@Transactional(readOnly = true)
@RequiredArgsConstructor 
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;
}
