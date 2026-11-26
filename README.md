# Workout Tracker

A full-stack workout planning and logging application built with **Java (Spring Boot)**, **Spring Data JPA (Hibernate)**, **PostgreSQL**, and **JWT** authentication on the backend, paired with **TypeScript**, **Angular**, and **Bootstrap** on the frontend.

The app supports home (`home`), gym (`gym`), and street workout park (`street_workout`) sessions, unilateral/per-side exercise logging, muscle group load visualization, and switching workout environments on the fly with exercise alternatives.

---

## Core Concepts

* **Separation of plans (`workout_plans`) and logged sessions (`workout_sessions`):** workout templates and plans remain intact even if a user changes sets, weights, reps, or swaps exercises during an actual workout session.
* **Templates without a separate table:** workout plans use an `is_template` flag so reusable templates and custom plans share a single, clean model.
* **Environment and equipment filtering:** exercises can belong to multiple environments (`home`, `gym`, `street_workout`), and users can store their available equipment (`user_equipment`) so workouts can be filtered to match their location and gear.
* **Same-day environment switching:** if a user plans a home workout but decides to go to a street workout park instead, the session environment can be switched and incompatible exercises can be replaced using `exercise_alternatives` (`match_score`), tracking the original exercise via `replaced_from_exercises_id`.
* **Unilateral / per-side logging:** `exercises.is_unilateral` marks side-specific movements, while `workout_sets.side` (`both`, `left`, `right`) allows logging combined or separate left/right sets.
* **Muscle group visualization and progress tracking:** `muscle_groups` (`code`, `body_region`) and `exercise_muscles` (`role`, `contribution_pct`) support aggregating training volume/load per muscle group as well as tracking progress over time.

---

## Tech Stack

* **Backend:** Java, Spring Boot, Spring Security + JWT, Spring Data JPA (Hibernate), Bean Validation
* **Database:** PostgreSQL (schema generated from JPA entities)
* **Frontend:** TypeScript, Angular, Bootstrap
* **Development Environment:** Docker (PostgreSQL)

---

## Planned Features

* **Authentication & User Preferences:** registration, login with JWT, metric/imperial unit preference (`unit_system`), and per-environment available equipment management.
* **Exercise Library & Muscle Groups:** browse and create built-in or custom (`is_custom`) exercises with primary/secondary muscle mappings for muscle map visualization.
* **Environment & Equipment Filtering:** filter exercises and plans by `home`, `gym`, or `street_workout`, including filtering by the user's available equipment.
* **Workout Plans & Templates:** create, edit, and organize workout templates and plans with exercise ordering (`sort_order`) and target sets, reps, and rest times.
* **Workout Sessions & Environment Switching:** start/complete workout sessions, switch session environment with exercise substitutions, and log sets (`weight_kg`, `reps`, `duration_seconds`, `rpe`, `set_type`, `side`).
* **Analytics & Muscle Load:** aggregate muscle group workload for visual muscle charts and track exercise progression over time.

---

## Planned REST API Endpoints (`/api/v1`)

### Auth & User
* `POST /api/v1/auth/register` – register a new user
* `POST /api/v1/auth/login` – authenticate user and issue a JWT token
* `GET /api/v1/users/me` – get current user profile and preferences
* `PATCH /api/v1/users/me/preferences` – update unit system (`metric` / `imperial`)
* `GET /api/v1/users/me/equipment` – list user equipment
* `PUT /api/v1/users/me/equipment` – update available equipment per environment

### Exercises & Muscle Groups
* `GET /api/v1/muscles` – list muscle groups
* `GET /api/v1/exercises` – list and filter exercises (`environment`, `equipment`, `muscleGroupId`, `onlyAvailableEquipment`, `q`)
* `POST /api/v1/exercises` – create a custom exercise (`is_custom = true`)
* `GET /api/v1/exercises/{id}` – get exercise details, muscles, and alternatives
* `GET /api/v1/exercises/{id}/alternatives` – get alternative exercises for substitution

### Workout Plans & Templates
* `GET /api/v1/workout-plans` – list workout plans and templates
* `POST /api/v1/workout-plans` – create a new workout plan or template
* `GET /api/v1/workout-plans/{id}` – get workout plan details with ordered exercises
* `PATCH /api/v1/workout-plans/{id}` – update a workout plan
* `DELETE /api/v1/workout-plans/{id}` – delete a workout plan

### Workout Sessions & Set Logging
* `POST /api/v1/workout-sessions` – start a workout session (freeform or from a plan)
* `POST /api/v1/workout-sessions/{id}/switch-environment` – switch session environment and suggest/apply exercise alternatives
* `GET /api/v1/workout-sessions` – list past and active workout sessions
* `GET /api/v1/workout-sessions/{id}` – get session details and logged sets
* `PATCH /api/v1/workout-sessions/{id}/complete` – mark a session as completed
* `POST /api/v1/workout-sessions/{id}/sets` – log a new set
* `PATCH /api/v1/workout-sets/{setId}` – update a logged set
* `DELETE /api/v1/workout-sets/{setId}` – delete a logged set

### Analytics
* `GET /api/v1/analytics/muscle-load` – get aggregated muscle group load over a date range
* `GET /api/v1/analytics/exercises/{exerciseId}/progress` – get exercise progression metrics over time

---

## Planned Project Structure

```text
├── backend/                          # Java + Spring Boot + Spring Data JPA + JWT
│   └── src/main/java/.../
│       ├── config/                   # Security, JWT, CORS configuration
│       ├── shared/                   # Shared enums, common exceptions, base types
│       ├── auth/                     # Auth controller, service, JWT & DTOs
│       ├── user/                     # User & equipment controller, service, repository, entity, DTO
│       ├── exercise/                 # Exercise & muscle controller, service, repository, entity, DTO
│       ├── workoutplan/              # Workout plan & template controller, service, repository, entity, DTO
│       ├── workoutsession/           # Workout session & set logging controller, service, repository, entity, DTO
│       └── analytics/                # Muscle load & progression controller, service, repository, DTO
└── frontend/                         # TypeScript + Angular + Bootstrap
    └── src/app/
        ├── core/                     # Auth service, JWT interceptor, guards, API clients
        ├── shared/                   # Reusable Bootstrap UI & muscle chart components
        └── features/
            ├── auth/                 # Login & registration components
            ├── exercises/            # Exercise list/filter & custom exercise components
            ├── workout-plans/        # Plan & template builder components
            ├── workout-session/      # Active session, environment switcher & set logger components
            └── analytics/            # Muscle load chart & exercise progress components