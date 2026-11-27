package workout.app.musclegroup.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import workout.app.musclegroup.model.domain.MuscleGroup;

import java.util.List;

public interface MuscleGroupRepository extends JpaRepository<MuscleGroup, Long> {

    List<MuscleGroup> findByBodyRegion(String bodyRegion);

    List<MuscleGroup> findAllByOrderByNameAsc();
}
