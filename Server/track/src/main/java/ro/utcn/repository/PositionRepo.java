package ro.utcn.repository;

import org.springframework.data.repository.CrudRepository;
import ro.utcn.datastructures.Position;

/**
 * Created by MPT on 12/5/2017.
 */
public interface PositionRepo extends CrudRepository<Position, Long> {
}
