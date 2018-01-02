package ro.utcn.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ro.utcn.dao.structure.MapPointDAO;
import ro.utcn.datastructures.Position;
import ro.utcn.repository.PositionRepo;

import java.util.ArrayList;
import java.util.List;

/**
 * Created by MPT on 12/5/2017.
 */
@Service
public class PositionServiceImpl implements PositionService {
    private PositionRepo positionRepo;

    @Autowired
    public PositionServiceImpl(PositionRepo positionRepo){
        this.positionRepo = positionRepo;
    }

    @Override
    public void addNewPosition(Position position) {
        positionRepo.save(position);
    }

    @Override
    public List<Position> getAllPositions() {
        List<Position> positions = (List<Position>) positionRepo.findAll();
        return positions;
    }

    @Override
    public List<MapPointDAO> getAllMapPoints() {
        List<Position> positions = (List<Position>) positionRepo.findAll();
        List<MapPointDAO> mapPointDTOs = new ArrayList<MapPointDAO>();
        for (int i = 0; i < positions.size(); i++) {
            MapPointDAO mapPointDTO = new MapPointDAO();
            mapPointDTO.setLat(positions.get(i).getX());
            mapPointDTO.setLng(positions.get(i).getY());
            mapPointDTOs.add(mapPointDTO);
        }
        return mapPointDTOs;
    }

    @Override
    public List<MapPointDAO> getUserPoints(String user) {
        List<Position> allPositions = getAllPositions();
        List<MapPointDAO> userMapPoints = new ArrayList<MapPointDAO>();
        for (Position position : allPositions) {
            if (position.getDevice().equals(user)) {
                MapPointDAO mapPointDTO = new MapPointDAO();
                mapPointDTO.setLat(position.getX());
                mapPointDTO.setLng(position.getY());
                userMapPoints.add(mapPointDTO);
            }
        }
        return userMapPoints;
    }

    @Override
    public List<String> getAllUsers() {
        List<Position> allPositions = getAllPositions();
        List<String> allUsers = new ArrayList<String>();
        for (Position position : allPositions) {
            if (!allUsers.contains(position.getDevice())) {
                allUsers.add(position.getDevice());
            }
        }
        return allUsers;
    }
}
