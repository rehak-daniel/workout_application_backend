package workout.app.workoutmap.workoutplan.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import workout.app.workoutmap.workoutplan.model.domain.WorkoutPlan;
import workout.app.workoutmap.workoutplan.model.dto.UpdateWorkoutPlanRequestDto;
import workout.app.workoutmap.workoutplan.model.dto.WorkoutPlanResponseDto;
import workout.app.workoutmap.workoutplan.model.dto.WorkoutPlanExerciseResponseDto;
import workout.app.workoutmap.workoutplan.model.dto.CreateWorkoutPlanRequestDto;
import workout.app.workoutmap.workoutplan.model.dto.WorkoutPlanExerciseInputDto;
import workout.app.workoutmap.workoutplan.repository.WorkoutPlanRepository;
import workout.app.workoutmap.workoutplanexercise.model.domain.WorkoutPlanExercise;
import workout.app.user.model.domain.User;
import workout.app.user.repository.UserRepository;
import workout.app.exercisemap.exercise.model.domain.Exercise;
import workout.app.exercisemap.exercise.repository.ExerciseRepository;
import workout.app.shared.enums.WorkoutEnvironment;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class WorkoutPlanService {

    private final WorkoutPlanRepository workoutPlanRepository;
    private final UserRepository userRepository;
    private final ExerciseRepository exerciseRepository;

    public List<WorkoutPlanResponseDto> getWorkoutPlans(
            Long userId,
            Boolean template,
            WorkoutEnvironment environment
    ) {
        List<WorkoutPlan> workoutPlans = loadWorkoutPlansForUser(userId, template);
        List<WorkoutPlanResponseDto> workoutPlanResponsesDtoList = new ArrayList<>();

        if (workoutPlans == null || workoutPlans.isEmpty()) {
            return workoutPlanResponsesDtoList;
        }

        for (WorkoutPlan workoutPlan : workoutPlans) {
            if (workoutPlan == null) {
                continue;
            }
            if (environment != null && workoutPlan.getEnvironment() != environment) {
                continue;
            }
            workoutPlanResponsesDtoList.add(mapWorkoutPlanToResponseDto(workoutPlan));
        }

        return workoutPlanResponsesDtoList;
    }

    public WorkoutPlanResponseDto getById(Long id) {
        WorkoutPlan workoutPlan = findWorkoutPlanById(id);
        return mapWorkoutPlanToResponseDto(workoutPlan);
    }

    @Transactional
    public WorkoutPlanResponseDto createWorkoutPlan(CreateWorkoutPlanRequestDto createWorkoutPlanRequestDto) {
        validateCreateRequest(createWorkoutPlanRequestDto);
        User user = findUserById(createWorkoutPlanRequestDto.userId());

        WorkoutPlan workoutPlan = new WorkoutPlan();
        workoutPlan.setUser(user);
        workoutPlan.setName(createWorkoutPlanRequestDto.name().trim());
        workoutPlan.setDescription(createWorkoutPlanRequestDto.description());
        workoutPlan.setEnvironment(createWorkoutPlanRequestDto.environment());
        workoutPlan.setTemplate(Boolean.TRUE.equals(createWorkoutPlanRequestDto.template()));

        if (createWorkoutPlanRequestDto.exercises() != null && !createWorkoutPlanRequestDto.exercises().isEmpty()) {
            attachExercisesToWorkoutPlan(workoutPlan, createWorkoutPlanRequestDto.exercises());
        }

        WorkoutPlan savedWorkoutPlan = workoutPlanRepository.save(workoutPlan);
        return mapWorkoutPlanToResponseDto(savedWorkoutPlan);
    }

    @Transactional
    public WorkoutPlanResponseDto updateWorkoutPlan(Long id, UpdateWorkoutPlanRequestDto updateWorkoutPlanRequestDto) {
        WorkoutPlan workoutPlan = findWorkoutPlanById(id);

        if (updateWorkoutPlanRequestDto != null) {
            applyWorkoutPlanUpdates(workoutPlan, updateWorkoutPlanRequestDto);

            if (updateWorkoutPlanRequestDto.exercises() != null) {
                workoutPlan.getExercises().clear();
                workoutPlanRepository.flush();
                attachExercisesToWorkoutPlan(workoutPlan, updateWorkoutPlanRequestDto.exercises());
            }
        }

        WorkoutPlan updatedWorkoutPlan = workoutPlanRepository.save(workoutPlan);
        return mapWorkoutPlanToResponseDto(updatedWorkoutPlan);
    }

    @Transactional
    public void deleteWorkoutPlan(Long id) {
        if (!workoutPlanRepository.existsById(id)) {
            throw new IllegalArgumentException("Workout plan not found with id: " + id);
        }
        workoutPlanRepository.deleteById(id);
    }

    // --- Validation & entity lookup ---

    private void validateCreateRequest(CreateWorkoutPlanRequestDto createWorkoutPlanRequestDto) {
        if (createWorkoutPlanRequestDto == null) {
            throw new IllegalArgumentException("Workout plan request must not be null");
        }
        if (createWorkoutPlanRequestDto.userId() == null) {
            throw new IllegalArgumentException("User id is required");
        }
        if (createWorkoutPlanRequestDto.name() == null || createWorkoutPlanRequestDto.name().isBlank()) {
            throw new IllegalArgumentException("Workout plan name is required");
        }
    }

    private List<WorkoutPlan> loadWorkoutPlansForUser(Long userId, Boolean template) {
        if (template != null) {
            return workoutPlanRepository.findByUserIdAndTemplateOrderByNameAsc(userId, template);
        }
        return workoutPlanRepository.findByUserIdOrderByUpdatedAtDesc(userId);
    }

    private WorkoutPlan findWorkoutPlanById(Long id) {
        return workoutPlanRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Workout plan not found with id: " + id));
    }

    private User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));
    }

    // --- Entity building & associations ---

    private void applyWorkoutPlanUpdates(WorkoutPlan workoutPlan, UpdateWorkoutPlanRequestDto updateWorkoutPlanRequestDto) {
        if (updateWorkoutPlanRequestDto.name() != null && !updateWorkoutPlanRequestDto.name().isBlank()) {
            workoutPlan.setName(updateWorkoutPlanRequestDto.name().trim());
        }
        if (updateWorkoutPlanRequestDto.description() != null) {
            workoutPlan.setDescription(updateWorkoutPlanRequestDto.description());
        }
        if (updateWorkoutPlanRequestDto.environment() != null) {
            workoutPlan.setEnvironment(updateWorkoutPlanRequestDto.environment());
        }
        if (updateWorkoutPlanRequestDto.template() != null) {
            workoutPlan.setTemplate(updateWorkoutPlanRequestDto.template());
        }
    }

    private void attachExercisesToWorkoutPlan(WorkoutPlan workoutPlan, List<WorkoutPlanExerciseInputDto> workoutPlanExerciseInputDtoList) {
        Set<Integer> usedSortOrders = new HashSet<>();

        for (WorkoutPlanExerciseInputDto workoutPlanExerciseInputDto : workoutPlanExerciseInputDtoList) {
            if (workoutPlanExerciseInputDto == null) {
                continue;
            }
            if (!usedSortOrders.add(workoutPlanExerciseInputDto.sortOrder())) {
                throw new IllegalArgumentException("Duplicate sortOrder in workout plan: " + workoutPlanExerciseInputDto.sortOrder());
            }

            Exercise exercise = exerciseRepository.findById(workoutPlanExerciseInputDto.exerciseId())
                    .orElseThrow(() -> new IllegalArgumentException(
                            "Exercise not found with id: " + workoutPlanExerciseInputDto.exerciseId()
                    ));

            WorkoutPlanExercise item = new WorkoutPlanExercise();
            item.setWorkoutPlan(workoutPlan);
            item.setExercise(exercise);
            item.setSortOrder(workoutPlanExerciseInputDto.sortOrder());
            item.setTargetSets(workoutPlanExerciseInputDto.targetSets());
            item.setTargetReps(workoutPlanExerciseInputDto.targetReps());
            item.setRestSeconds(workoutPlanExerciseInputDto.restSeconds());

            workoutPlan.getExercises().add(item);
        }
    }

    // --- Mapping ---

    private WorkoutPlanResponseDto mapWorkoutPlanToResponseDto(WorkoutPlan workoutPlan) {
        List<WorkoutPlanExerciseResponseDto> workoutPlanExerciseResponseDtoList = mapWorkoutPlanExercises(workoutPlan);

        Long userId = workoutPlan.getUser() != null ? workoutPlan.getUser().getId() : null;

        return new WorkoutPlanResponseDto(
                workoutPlan.getId(),
                userId,
                workoutPlan.getName(),
                workoutPlan.getDescription(),
                workoutPlan.getEnvironment(),
                workoutPlan.getTemplate(),
                workoutPlan.getCreatedAt(),
                workoutPlan.getUpdatedAt(),
                workoutPlanExerciseResponseDtoList
        );
    }

    private List<WorkoutPlanExerciseResponseDto> mapWorkoutPlanExercises(WorkoutPlan workoutPlan) {
        List<WorkoutPlanExerciseResponseDto> workoutPlanExerciseList = new ArrayList<>();
        if (workoutPlan.getExercises() == null || workoutPlan.getExercises().isEmpty()) {
            return workoutPlanExerciseList;
        }

        for (WorkoutPlanExercise workoutPlanExercise : workoutPlan.getExercises()) {
            if (workoutPlanExercise == null || workoutPlanExercise.getExercise() == null) {
                continue;
            }
            Exercise exercise = workoutPlanExercise.getExercise();
            workoutPlanExerciseList.add(new WorkoutPlanExerciseResponseDto(
                    workoutPlanExercise.getId(),
                    exercise.getId(),
                    exercise.getName(),
                    exercise.getUnilateral(),
                    workoutPlanExercise.getSortOrder(),
                    workoutPlanExercise.getTargetSets(),
                    workoutPlanExercise.getTargetReps(),
                    workoutPlanExercise.getRestSeconds()
            ));
        }

        return workoutPlanExerciseList;
    }
}
