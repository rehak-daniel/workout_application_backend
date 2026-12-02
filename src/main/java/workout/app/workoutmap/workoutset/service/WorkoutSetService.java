package workout.app.workoutmap.workoutset.service;

import workout.app.exercisemap.exercise.repository.ExerciseRepository;
import workout.app.workoutmap.workoutsession.repository.WorkoutSessionRepository;
import workout.app.workoutmap.workoutset.repository.WorkoutSetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import workout.app.workoutmap.workoutset.model.domain.WorkoutSet;
import workout.app.workoutmap.workoutset.model.dto.LogWorkoutSetRequestDto;
import workout.app.workoutmap.workoutset.model.dto.UpdateWorkoutSetRequestDto;
import workout.app.workoutmap.workoutset.model.dto.WorkoutSetResponseDto;
import workout.app.workoutmap.workoutsession.model.domain.WorkoutSession;
import workout.app.exercisemap.exercise.model.domain.Exercise;
import workout.app.shared.enums.SetSide;
import workout.app.shared.enums.SetType;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class WorkoutSetService {

    private final WorkoutSetRepository workoutSetRepository;
    private final WorkoutSessionRepository workoutSessionRepository;
    private final ExerciseRepository exerciseRepository;

    @Transactional
    public WorkoutSetResponseDto logSet(Long sessionId, LogWorkoutSetRequestDto logWorkoutSetRequestDto) {
        validateLogRequest(logWorkoutSetRequestDto);

        WorkoutSession workoutSession = findSessionById(sessionId);
        Exercise exercise = findExerciseById(logWorkoutSetRequestDto.exerciseId());
        Exercise replacedFromExercise = resolveReplacedFromExercise(logWorkoutSetRequestDto.replacedFromExerciseId());

        WorkoutSet workoutSet = buildWorkoutSet(logWorkoutSetRequestDto, workoutSession, exercise, replacedFromExercise);
        if (workoutSession.getSets() != null) {
            workoutSession.getSets().add(workoutSet);
        }

        WorkoutSet savedWorkoutSet = workoutSetRepository.save(workoutSet);
        return mapSetToResponseDto(savedWorkoutSet);
    }

    @Transactional
    public WorkoutSetResponseDto updateSet(Long setId, UpdateWorkoutSetRequestDto updateWorkoutSetRequestDto) {
        WorkoutSet workoutSet = findSetById(setId);

        if (updateWorkoutSetRequestDto != null) {
            applySetUpdates(workoutSet, updateWorkoutSetRequestDto);
        }

        WorkoutSet updatedSet = workoutSetRepository.save(workoutSet);
        return mapSetToResponseDto(updatedSet);
    }

    @Transactional
    public void deleteSet(Long setId) {
        if (!workoutSetRepository.existsById(setId)) {
            throw new IllegalArgumentException("Workout set not found with id: " + setId);
        }
        workoutSetRepository.deleteById(setId);
    }

    // --- Validation & entity lookup ---

    private void validateLogRequest(LogWorkoutSetRequestDto logWorkoutSetRequestDto) {
        if (logWorkoutSetRequestDto == null) {
            throw new IllegalArgumentException("Workout set request must not be null");
        }
        if (logWorkoutSetRequestDto.exerciseId() == null) {
            throw new IllegalArgumentException("Exercise id is required");
        }
    }

    private WorkoutSession findSessionById(Long sessionId) {
        return workoutSessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Workout session not found with id: " + sessionId));
    }

    private Exercise findExerciseById(Long exerciseId) {
        return exerciseRepository.findById(exerciseId)
                .orElseThrow(() -> new IllegalArgumentException("Exercise not found with id: " + exerciseId));
    }

    private WorkoutSet findSetById(Long setId) {
        return workoutSetRepository.findById(setId)
                .orElseThrow(() -> new IllegalArgumentException("Workout set not found with id: " + setId));
    }

    private Exercise resolveReplacedFromExercise(Long replacedFromExerciseId) {
        if (replacedFromExerciseId == null) {
            return null;
        }
        return exerciseRepository.findById(replacedFromExerciseId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Replaced exercise not found with id: " + replacedFromExerciseId
                ));
    }

    // --- Entity building & updates ---

    private WorkoutSet buildWorkoutSet(
            LogWorkoutSetRequestDto logWorkoutSetRequestDto,
            WorkoutSession workoutSession,
            Exercise exercise,
            Exercise replacedFromExercise
    ) {
        WorkoutSet workoutSet = new WorkoutSet();
        workoutSet.setWorkoutSession(workoutSession);
        workoutSet.setExercise(exercise);
        workoutSet.setReplacedFromExercise(replacedFromExercise);
        workoutSet.setSetNumber(logWorkoutSetRequestDto.setNumber());
        workoutSet.setSetType(logWorkoutSetRequestDto.setType() != null ? logWorkoutSetRequestDto.setType() : SetType.WORKSET);
        workoutSet.setSide(logWorkoutSetRequestDto.side() != null ? logWorkoutSetRequestDto.side() : SetSide.BOTH);
        workoutSet.setWeightKg(logWorkoutSetRequestDto.weightKg());
        workoutSet.setReps(logWorkoutSetRequestDto.reps());
        workoutSet.setDurationSeconds(logWorkoutSetRequestDto.durationSeconds());
        workoutSet.setRpe(logWorkoutSetRequestDto.rpe());
        return workoutSet;
    }

    private void applySetUpdates(WorkoutSet workoutSet, UpdateWorkoutSetRequestDto updateWorkoutSetRequestDto) {
        if (updateWorkoutSetRequestDto.exerciseId() != null) {
            Exercise exercise = findExerciseById(updateWorkoutSetRequestDto.exerciseId());
            workoutSet.setExercise(exercise);
        }
        if (updateWorkoutSetRequestDto.setType() != null) {
            workoutSet.setSetType(updateWorkoutSetRequestDto.setType());
        }
        if (updateWorkoutSetRequestDto.side() != null) {
            workoutSet.setSide(updateWorkoutSetRequestDto.side());
        }
        if (updateWorkoutSetRequestDto.weightKg() != null) {
            workoutSet.setWeightKg(updateWorkoutSetRequestDto.weightKg());
        }
        if (updateWorkoutSetRequestDto.reps() != null) {
            workoutSet.setReps(updateWorkoutSetRequestDto.reps());
        }
        if (updateWorkoutSetRequestDto.durationSeconds() != null) {
            workoutSet.setDurationSeconds(updateWorkoutSetRequestDto.durationSeconds());
        }
        if (updateWorkoutSetRequestDto.rpe() != null) {
            workoutSet.setRpe(updateWorkoutSetRequestDto.rpe());
        }
    }

    // --- DTO mapping ---

    public WorkoutSetResponseDto workoutSetToResponseDto(WorkoutSet workoutSet) {
        return mapSetToResponseDto(workoutSet);
    }

    private WorkoutSetResponseDto mapSetToResponseDto(WorkoutSet workoutSet) {
        if (workoutSet == null) {
            return null;
        }

        Long exerciseId = workoutSet.getExercise() != null ? workoutSet.getExercise().getId() : null;
        String exerciseName = workoutSet.getExercise() != null ? workoutSet.getExercise().getName() : null;

        Long replacedFromId = workoutSet.getReplacedFromExercise() != null ? workoutSet.getReplacedFromExercise().getId() : null;
        String replacedFromName = workoutSet.getReplacedFromExercise() != null ? workoutSet.getReplacedFromExercise().getName() : null;

        return new WorkoutSetResponseDto(
                workoutSet.getId(),
                exerciseId,
                exerciseName,
                replacedFromId,
                replacedFromName,
                workoutSet.getSetNumber(),
                workoutSet.getSetType(),
                workoutSet.getSide(),
                workoutSet.getWeightKg(),
                workoutSet.getReps(),
                workoutSet.getDurationSeconds(),
                workoutSet.getRpe(),
                workoutSet.getCompletedAt()
        );
    }
}
