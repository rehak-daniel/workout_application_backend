package workout.app.musclegroup.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import workout.app.musclegroup.repository.MuscleGroupRepository;
import workout.app.musclegroup.model.dto.GetAllMuscleGroupDto;
import workout.app.musclegroup.model.domain.MuscleGroup;

import java.util.List;

@Service 
@RequiredArgsConstructor 
@Transactional(readOnly = true)
public class MuscleGroupService {
    
    private final MuscleGroupRepository muscleGroupRepository;

    public List<GetAllMuscleGroupDto> getAllMuscleGroups(String bodyRegion) {
        List<MuscleGroup> muscleGroups = (bodyRegion != null && !bodyRegion.isBlank())
            ? muscleGroupRepository.findByBodyRegion(bodyRegion.trim())
            : muscleGroupRepository.findAllByOrderByNameAsc();

        return muscleGroups.stream()
            .map(this::mapMuscleGroupEntityToDto)
            .toList();
    }

    private GetAllMuscleGroupDto mapMuscleGroupEntityToDto(MuscleGroup muscleGroup) {
        return new GetAllMuscleGroupDto(
            muscleGroup.getId(),
            muscleGroup.getCode(),
            muscleGroup.getName(),
            muscleGroup.getBodyRegion()
        );
    }
}
