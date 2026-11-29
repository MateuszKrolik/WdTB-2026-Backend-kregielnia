package pl.wsb.kregielnia.lane.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.wsb.kregielnia.lane.entity.BowlingLane;

public interface BowlingLaneRepository extends JpaRepository<BowlingLane, Long> {
}
