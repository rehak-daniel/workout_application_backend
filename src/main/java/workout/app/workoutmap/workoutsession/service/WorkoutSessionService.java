package workout.app.workoutmap.workoutsession.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import workout.app.workoutmap.workoutsession.repository.WorkoutSessionRepository;
import workout.app.workoutmap.workoutplan.repository.WorkoutPlanRepository;
import workout.app.workoutmap.workoutplanexercise.model.domain.WorkoutPlanExercise;
import workout.app.user.repository.UserRepository;
import workout.app.workoutmap.workoutsession.model.domain.WorkoutSession;
import workout.app.workoutmap.workoutsession.model.dto.ExerciseSubstitutionSuggestionDto;
import workout.app.workoutmap.workoutsession.model.dto.StartWorkoutSessionRequestDto;
import workout.app.workoutmap.workoutsession.model.dto.SwitchEnvironmentRequestDto;
import workout.app.workoutmap.workoutsession.model.dto.SwitchEnvironmentResponseDto;
import workout.app.workoutmap.workoutsession.model.dto.WorkoutSessionResponseDto;
import workout.app.workoutmap.workoutset.model.domain.WorkoutSet;
import workout.app.workoutmap.workoutset.model.dto.WorkoutSetResponseDto;
import workout.app.workoutmap.workoutset.service.WorkoutSetService;
import workout.app.shared.enums.WorkoutEnvironment;
import workout.app.workoutmap.workoutplan.model.domain.WorkoutPlan;
import workout.app.user.model.domain.User;
import workout.app.exercisemap.exercise.model.domain.Exercise;
import workout.app.exercisemap.exercisealternative.model.domain.ExerciseAlternative;
import workout.app.exercisemap.exerciseenvironment.model.domain.ExerciseEnvironment;

import java.util.List;
import java.time.Instant;
import java.util.ArrayList;


@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class WorkoutSessionService {

    private final WorkoutSessionRepository workoutSessionRepository;
    private final WorkoutPlanRepository workoutPlanRepository;
    private final UserRepository userRepository;
    private final WorkoutSetService workoutSetService;

    public List<WorkoutSessionResponseDto> getWorkoutSessions(Long userId) {
        List<WorkoutSession> workoutSessions = workoutSessionRepository.findByUserIdOrderByStartedAtDesc(userId);
        List<WorkoutSessionResponseDto> workoutSessionResponseDtoList = new ArrayList<>();

        if (workoutSessions == null || workoutSessions.isEmpty()) {
            return workoutSessionResponseDtoList;
        }

        for (WorkoutSession workoutSession : workoutSessions) {
            if (workoutSession == null) {
                continue;
            }
            workoutSessionResponseDtoList.add(mapSessionToResponseDto(workoutSession));
        }

        return workoutSessionResponseDtoList;
    }

    public WorkoutSessionResponseDto getById(Long id) {
        WorkoutSession workoutSession = findSessionById(id);
        return mapSessionToResponseDto(workoutSession);
    }

    @Transactional
    public WorkoutSessionResponseDto startSession(StartWorkoutSessionRequestDto startWorkoutSessionRequestDto) {
        validateStartRequest(startWorkoutSessionRequestDto);
        User user = findUserById(startWorkoutSessionRequestDto.userId());
        WorkoutPlan workoutPlan = resolveWorkoutPlan(startWorkoutSessionRequestDto.workoutPlanId());

        WorkoutSession workoutSession = buildWorkoutSession(startWorkoutSessionRequestDto, user, workoutPlan);
        WorkoutSession savedWorkoutSession = workoutSessionRepository.save(workoutSession);
        return mapSessionToResponseDto(savedWorkoutSession);
    }

    @Transactional
    public SwitchEnvironmentResponseDto switchEnvironment(Long sessionId, SwitchEnvironmentRequestDto request) {
        WorkoutSession workoutSession = findSessionById(sessionId);

        WorkoutEnvironment previousEnvironment = workoutSession.getEnvironment();
        WorkoutEnvironment newEnvironment = request != null ? request.newEnvironment() : null;

        workoutSession.setEnvironment(newEnvironment);
        workoutSessionRepository.save(workoutSession);

        List<ExerciseSubstitutionSuggestionDto> exerciseSubstitutionSuggestions = buildSubstitutionSuggestions(workoutSession, newEnvironment);
        return new SwitchEnvironmentResponseDto(workoutSession.getId(), previousEnvironment, newEnvironment, exerciseSubstitutionSuggestions);
    }

    @Transactional
    public WorkoutSessionResponseDto completeSession(Long sessionId) {
        WorkoutSession workoutSession = findSessionById(sessionId);

        if (workoutSession.getCompletedAt() == null) {
            workoutSession.setCompletedAt(Instant.now());
        }

        WorkoutSession savedWorkoutSession = workoutSessionRepository.save(workoutSession);
        return mapSessionToResponseDto(savedWorkoutSession);
    }

    // --- Validation & entity lookup ---

    private void validateStartRequest(StartWorkoutSessionRequestDto startWorkoutSessionRequestDto) {
        if (startWorkoutSessionRequestDto == null) {
            throw new IllegalArgumentException("Start session request must not be null");
        }
        if (startWorkoutSessionRequestDto.userId() == null) {
            throw new IllegalArgumentException("User id is required");
        }
    }

    private WorkoutSession findSessionById(Long sessionId) {
        return workoutSessionRepository.findById(sessionId)
                .orElseThrow(() -> new IllegalArgumentException("Workout session not found with id: " + sessionId));
    }

    private User findUserById(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("User not found with id: " + userId));
    }

    private WorkoutPlan resolveWorkoutPlan(Long workoutPlanId) {
        if (workoutPlanId == null) {
            return null;
        }
        return workoutPlanRepository.findById(workoutPlanId)
                .orElseThrow(() -> new IllegalArgumentException("Workout plan not found with id: " + workoutPlanId));
    }

    // --- Entity building & substitution logic ---

    private WorkoutSession buildWorkoutSession(
            StartWorkoutSessionRequestDto startWorkoutSessionRequestDto,
            User user,
            WorkoutPlan workoutPlan
    ) {
        WorkoutSession workoutSession = new WorkoutSession();
        workoutSession.setUser(user);
        workoutSession.setWorkoutPlan(workoutPlan);
        workoutSession.setEnvironment(startWorkoutSessionRequestDto.environment());
        workoutSession.setNotes(startWorkoutSessionRequestDto.notes());
        return workoutSession;
    }

    private List<ExerciseSubstitutionSuggestionDto> buildSubstitutionSuggestions(
            WorkoutSession workoutSession,
            WorkoutEnvironment targetEnvironment
    ) {
        List<ExerciseSubstitutionSuggestionDto> ExerciseSubstitutionSuggestions = new ArrayList<>();
        if (workoutSession.getWorkoutPlan() == null || workoutSession.getWorkoutPlan().getExercises() == null) {
            return ExerciseSubstitutionSuggestions;
        }

        for (WorkoutPlanExercise workoutPlanExercise : workoutSession.getWorkoutPlan().getExercises()) {
            if (workoutPlanExercise == null || workoutPlanExercise.getExercise() == null) {
                continue;
            }
            ExerciseSubstitutionSuggestions.add(createSuggestionForExercise(workoutPlanExercise.getExercise(), targetEnvironment));
        }

        return ExerciseSubstitutionSuggestions;
    }

    private ExerciseSubstitutionSuggestionDto createSuggestionForExercise(
            Exercise originalExercise,
            WorkoutEnvironment targetEnvironment
    ) {
        if (isCompatibleWithEnvironment(originalExercise, targetEnvironment)) {
            return new ExerciseSubstitutionSuggestionDto(
                    originalExercise.getId(),
                    originalExercise.getName(),
                    true,
                    null,
                    null,
                    null
            );
        }

        ExerciseAlternative BestExerciseAlternative = findBestAlternative(originalExercise, targetEnvironment);
        if (BestExerciseAlternative != null && BestExerciseAlternative.getAlternativeExercise() != null) {
            Exercise alternativeExercise = BestExerciseAlternative.getAlternativeExercise();
            return new ExerciseSubstitutionSuggestionDto(
                    originalExercise.getId(),
                    originalExercise.getName(),
                    false,
                    alternativeExercise.getId(),
                    alternativeExercise.getName(),
                    BestExerciseAlternative.getMatchScore()
            );
        }

        return new ExerciseSubstitutionSuggestionDto(
                originalExercise.getId(),
                originalExercise.getName(),
                false,
                null,
                null,
                null
        );
    }

    private ExerciseAlternative findBestAlternative(Exercise originalExercise, WorkoutEnvironment targetEnvironment) {
        if (originalExercise.getAlternatives() == null || originalExercise.getAlternatives().isEmpty()) {
            return null;
        }

        ExerciseAlternative bestExerciseAlternative = null;
        for (ExerciseAlternative alternativeExercise : originalExercise.getAlternatives()) {
            if (alternativeExercise == null || alternativeExercise.getAlternativeExercise() == null) {
                continue;
            }
            if (!isCompatibleWithEnvironment(alternativeExercise.getAlternativeExercise(), targetEnvironment)) {
                continue;
            }
            if (bestExerciseAlternative == null || alternativeExercise.getMatchScore() > bestExerciseAlternative.getMatchScore()) {
                bestExerciseAlternative = alternativeExercise;
            }
        }

        return bestExerciseAlternative;
    }

    private boolean isCompatibleWithEnvironment(Exercise exercise, WorkoutEnvironment environment) {
        if (exercise == null || environment == null || exercise.getEnvironments() == null) {
            return false;
        }

        for (ExerciseEnvironment exerciseEnvironment : exercise.getEnvironments()) {
            if (exerciseEnvironment != null && exerciseEnvironment.getId() != null && exerciseEnvironment.getId().getEnvironment() == environment) {
                return true;
            }
        }

        return false;
    }

    // --- DTO mapping ---

    private WorkoutSessionResponseDto mapSessionToResponseDto(WorkoutSession workoutSession) {
        List<WorkoutSetResponseDto> workoutSetResponses = mapSessionSets(workoutSession);
        Long userId = workoutSession.getUser() != null ? workoutSession.getUser().getId() : null;
        Long planId = workoutSession.getWorkoutPlan() != null ? workoutSession.getWorkoutPlan().getId() : null;
        String planName = workoutSession.getWorkoutPlan() != null ? workoutSession.getWorkoutPlan().getName() : null;

        return new WorkoutSessionResponseDto(
                workoutSession.getId(),
                userId,
                planId,
                planName,
                workoutSession.getEnvironment(),
                workoutSession.getStartedAt(),
                workoutSession.getCompletedAt(),
                workoutSession.getNotes(),
                workoutSetResponses
        );
    }

    private List<WorkoutSetResponseDto> mapSessionSets(WorkoutSession workoutSession) {
        List<WorkoutSetResponseDto> workoutSetResponses = new ArrayList<>();
        if (workoutSession.getSets() == null || workoutSession.getSets().isEmpty()) {
            return workoutSetResponses;
        }

        for (WorkoutSet workoutSet : workoutSession.getSets()) {
            if (workoutSet == null) {
                continue;
            }
            workoutSetResponses.add(workoutSetService.workoutSetToResponseDto(workoutSet));
        }

        return workoutSetResponses;
    }
}
