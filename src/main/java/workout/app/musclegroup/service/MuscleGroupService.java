package workout.app.musclegroup.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import workout.app.musclegroup.repository.MuscleGroupRepository;

@Service 
@RequiredArgsConstructor 
@Transactional(readOnly = true)
public class MuscleGroupService {
    
    private final MuscleGroupRepository muscleGroupRepository;
}
