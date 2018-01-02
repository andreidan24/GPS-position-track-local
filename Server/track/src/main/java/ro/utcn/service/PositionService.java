package ro.utcn.service;

import ro.utcn.dao.structure.MapPointDAO;
import ro.utcn.datastructures.Position;

import java.util.List;

/**
 * Created by MPT on 12/5/2017.
 */
public interface PositionService {
    void addNewPosition(Position position);

    List<Position> getAllPositions();

    List<MapPointDAO> getAllMapPoints();

    List<MapPointDAO> getUserPoints(String user);

    List<String> getAllUsers();
}
