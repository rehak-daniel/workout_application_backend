package workout.app.exercisemap.exercise.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import workout.app.equipment.model.domain.Equipment;
import workout.app.equipment.repository.EquipmentRepository;
import workout.app.exercisemap.exercise.model.domain.Exercise;
import workout.app.exercisemap.exercise.model.dto.CreateExerciseDto;
import workout.app.exercisemap.exercise.model.dto.ExerciseMuscleInputDto;
import workout.app.exercisemap.exercise.model.dto.ExerciseMuscleResponseDto;
import workout.app.exercisemap.exercise.model.dto.ExerciseResponseDto;
import workout.app.exercisemap.exercise.repository.ExerciseRepository;
import workout.app.exercisemap.exerciseenvironment.model.domain.ExerciseEnvironment;
import workout.app.exercisemap.exercisemuscle.model.domain.ExerciseMuscle;
import workout.app.musclegroup.model.domain.MuscleGroup;
import workout.app.musclegroup.repository.MuscleGroupRepository;
import workout.app.shared.enums.WorkoutEnvironment;
import workout.app.user.model.domain.User;
import workout.app.user.repository.UserRepository;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class ExerciseService {

    private final ExerciseRepository exerciseRepository;
    private final MuscleGroupRepository muscleGroupRepository;
    private final EquipmentRepository equipmentRepository;
    private final UserRepository userRepository;

    public List<ExerciseResponseDto> getExercises(
            WorkoutEnvironment environment,
            Long equipmentId,
            Long muscleGroupId
    ) {
        List<Exercise> exercises = exerciseRepository.findAll();
        List<ExerciseResponseDto> exerciseResponseDtoList = new ArrayList<>();

        for (Exercise exercise : exercises) {
            if (exercise == null) {
                continue;
            }
            if (environment != null && !matchesEnvironment(exercise, environment)) {
                continue;
            }
            if (equipmentId != null && !matchesEquipment(exercise, equipmentId)) {
                continue;
            }
            if (muscleGroupId != null && !matchesMuscleGroup(exercise, muscleGroupId)) {
                continue;
            }

            exerciseResponseDtoList.add(mapExerciseEntityToDto(exercise));
        }

        return exerciseResponseDtoList;
    }

    public ExerciseResponseDto getById(Long id) {
        Exercise exercise = findExerciseById(id);
        return mapExerciseEntityToDto(exercise);
    }

    @Transactional
    public ExerciseResponseDto createCustomExercise(CreateExerciseDto request) {
        validateCreateRequest(request);

        User creatorUser = resolveCreator(request.createdByUserId());
        Set<Equipment> equipments = resolveEquipments(request.equipmentIds());

        Exercise exercise = buildCustomExercise(request, creatorUser, equipments);
        Exercise savedExercise = exerciseRepository.save(exercise);

        addEnvironments(savedExercise, request.environments());
        addMuscles(savedExercise, request.muscles());

        Exercise updatedExercise = exerciseRepository.save(savedExercise);
        return mapExerciseEntityToDto(updatedExercise);
    }

    // --- Helpers ---

    private void validateCreateRequest(CreateExerciseDto request) {
        if (request == null) {
            throw new IllegalArgumentException("Exercise request must not be null");
        }
        if (request.name() == null || request.name().isBlank()) {
            throw new IllegalArgumentException("Exercise name is required");
        }
    }

    private Exercise findExerciseById(Long id) {
        return exerciseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Exercise not found with id: " + id));
    }

    private User resolveCreator(Long createdByUserId) {
        if (createdByUserId == null) {
            return null;
        }
        return userRepository.findById(createdByUserId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + createdByUserId));
    }

    private Set<Equipment> resolveEquipments(Set<Long> equipmentIds) {
        Set<Equipment> equipments = new HashSet<>();
        if (equipmentIds == null || equipmentIds.isEmpty()) {
            return equipments;
        }

        List<Equipment> foundEquipments = equipmentRepository.findAllById(equipmentIds);
        equipments.addAll(foundEquipments);

        if (equipments.size() != equipmentIds.size()) {
            throw new IllegalArgumentException("One or more equipment IDs are invalid");
        }

        return equipments;
    }



    private Exercise buildCustomExercise(
            CreateExerciseDto createExerciseDto,
            User creatorUser,
            Set<Equipment> equipments
    ) {
        Exercise exercise = new Exercise();
        exercise.setName(createExerciseDto.name().trim());
        exercise.setDescription(createExerciseDto.description());
        exercise.setCustom(true);
        exercise.setUnilateral(createExerciseDto.unilateral());
        exercise.setCreatedByUser(creatorUser);
        exercise.setEquipments(equipments);
        return exercise;
    }

    private void addEnvironments(Exercise exercise, Set<WorkoutEnvironment> environments) {
        if (environments == null || environments.isEmpty()) {
            return;
        }

        for (WorkoutEnvironment env : environments) {
            if (env == null) {
                continue;
            }
            ExerciseEnvironment.ExerciseEnvironmentId environmentId =
                    new ExerciseEnvironment.ExerciseEnvironmentId(exercise.getId(), env);
            ExerciseEnvironment exerciseEnvironment = new ExerciseEnvironment(environmentId, exercise);
            exercise.getEnvironments().add(exerciseEnvironment);
        }
    }

    private void addMuscles(Exercise exercise, List<ExerciseMuscleInputDto> muscles) {
        if (muscles == null || muscles.isEmpty()) {
            return;
        }

        for (ExerciseMuscleInputDto input : muscles) {
            if (input == null) {
                continue;
            }
            MuscleGroup muscleGroup = muscleGroupRepository.findById(input.muscleGroupId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Muscle group not found with id: " + input.muscleGroupId()
                    ));

            ExerciseMuscle.ExerciseMuscleId exerciseMuscleId =
                    new ExerciseMuscle.ExerciseMuscleId(exercise.getId(), muscleGroup.getId());
            ExerciseMuscle exerciseMuscle = new ExerciseMuscle(
                    exerciseMuscleId,
                    exercise,
                    muscleGroup,
                    input.role(),
                    input.contributionPct()
            );
            exercise.getMuscles().add(exerciseMuscle);
        }
    }


    private boolean matchesEnvironment(Exercise exercise, WorkoutEnvironment environment) {
        if (exercise.getEnvironments() == null) {
            return false;
        }
        for (ExerciseEnvironment env : exercise.getEnvironments()) {
            if (env != null && env.getId() != null && env.getId().getEnvironment() == environment) {
                return true;
            }
        }
        return false;
    }

    private boolean matchesEquipment(Exercise exercise, Long equipmentId) {
        if (exercise.getEquipments() == null) {
            return false;
        }
        for (Equipment eq : exercise.getEquipments()) {
            if (eq != null && Objects.equals(eq.getId(), equipmentId)) {
                return true;
            }
        }
        return false;
    }

    private boolean matchesMuscleGroup(Exercise exercise, Long muscleGroupId) {
        if (exercise.getMuscles() == null) {
            return false;
        }
        for (ExerciseMuscle mg : exercise.getMuscles()) {
            if (mg != null && mg.getMuscleGroup() != null && Objects.equals(mg.getMuscleGroup().getId(), muscleGroupId)) {
                return true;
            }
        }
        return false;
    }

    // --- Mapping ---

    private ExerciseResponseDto mapExerciseEntityToDto(Exercise exercise) {
        Set<WorkoutEnvironment> environments = extractEnvironments(exercise);
        Set<String> equipmentCodes = extractEquipmentCodes(exercise);
        List<ExerciseMuscleResponseDto> exerciseMuscles = extractMuscles(exercise);

        return new ExerciseResponseDto(
                exercise.getId(),
                exercise.getName(),
                exercise.getDescription(),
                exercise.getCustom(),
                exercise.getUnilateral(),
                environments,
                equipmentCodes,
                exerciseMuscles
        );
    }

    private Set<WorkoutEnvironment> extractEnvironments(Exercise exercise) {
        Set<WorkoutEnvironment> environments = new HashSet<>();
        if (exercise.getEnvironments() == null) {
            return environments;
        }
        for (ExerciseEnvironment env : exercise.getEnvironments()) {
            if (env != null && env.getId() != null) {
                environments.add(env.getId().getEnvironment());
            }
        }
        return environments;
    }

    private Set<String> extractEquipmentCodes(Exercise exercise) {
        Set<String> equipmentCodes = new HashSet<>();
        if (exercise.getEquipments() == null) {
            return equipmentCodes;
        }
        for (Equipment eq : exercise.getEquipments()) {
            if (eq != null) {
                equipmentCodes.add(eq.getCode());
            }
        }
        return equipmentCodes;
    }

    private List<ExerciseMuscleResponseDto> extractMuscles(Exercise exercise) {
        List<ExerciseMuscleResponseDto> exerciseMuscles = new ArrayList<>();
        if (exercise.getMuscles() == null) {
            return exerciseMuscles;
        }
        for (ExerciseMuscle muscle : exercise.getMuscles()) {
            if (muscle == null || muscle.getMuscleGroup() == null) {
                continue;
            }
            MuscleGroup group = muscle.getMuscleGroup();
            exerciseMuscles.add(new ExerciseMuscleResponseDto(
                    group.getId(),
                    group.getCode(),
                    group.getName(),
                    muscle.getMuscleRole(),
                    muscle.getContributionPct()
            ));
        }
        return exerciseMuscles;
    }
}
