package workout.app.shared.constant;

import lombok.experimental.UtilityClass;

@UtilityClass 
public class EndpointPath {

    private static final String BASE_PATH = "/api/v1";

    public static class User {
        
    }

    public static class Equipment {

        public static final String BASE = BASE_PATH + "/equipments";
    }

    public static class MuscleGroup {
        
        public static final String BASE = BASE_PATH + "/muscles";
    }

    public static class Exercise {
        public static final String BASE = BASE_PATH + "/exercises";
        public static final String BY_ID = BASE + "/{id}";
        public static final String ALTERNATIVES = BY_ID + "/alternatives";
    }

    public static class WorkoutPlan {
        public static final String BASE = BASE_PATH + "/workout-plans";
        public static final String BY_ID = BASE + "/{id}";
    }

    public static class WorkoutSession {
        
    }

    public static class WorkoutSet {
        
    }
}
