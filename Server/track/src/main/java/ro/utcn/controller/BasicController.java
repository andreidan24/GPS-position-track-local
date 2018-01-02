package ro.utcn.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import ro.utcn.dao.structure.MapPointDAO;
import ro.utcn.dao.structure.PositionDAO;
import ro.utcn.datastructures.Position;
import ro.utcn.service.PositionService;

import java.util.List;

import static org.hibernate.internal.util.StringHelper.isNotEmpty;

/**
 * Created by MPT on 12/5/2017.
 */
@Controller
public class BasicController {
    private PositionService positionService;

    @Autowired
    public BasicController(PositionService positionService) {
        this.positionService = positionService;
    }

    @RequestMapping("/")
    public String greeting() {
        return "index";
    }

    @RequestMapping(value = "/add-new-position", method = RequestMethod.POST, headers = {"Content-type=application/json"})
    @ResponseBody
    public String addNewPosition(@RequestBody PositionDAO positionDAO) {
        Position position = new Position();
        position.setDevice(positionDAO.getDevice());
        position.setX(positionDAO.getX());
        position.setY(positionDAO.getY());
        positionService.addNewPosition(position);
        return "/";
    }

    @RequestMapping(value = "/get-all-points", method = RequestMethod.GET)
    @ResponseBody
    public List<MapPointDAO> getAllPositions() {
        return positionService.getAllMapPoints();
    }

    @RequestMapping(value = "/admin", method = RequestMethod.GET)
    public String getAdminPage() {
        return "admin";
    }

    @RequestMapping(value="/admin", method = RequestMethod.POST)
    @ResponseBody
    public String loginAdmin(@RequestParam("user") String user, @RequestParam("pass") String pass) {
        if(isNotEmpty(user) && isNotEmpty(pass)) {
            return "/listByName";
        }
        return null;
    }

    @RequestMapping(value = "/listByName", method = RequestMethod.GET)
    public String getAllUsersTracks() {
        return "/list-by-name";
    }

    @RequestMapping(value = "/get-all-users", method = RequestMethod.GET)
    @ResponseBody
    public List<String> getAllUsers() {
        return positionService.getAllUsers();
    }

    @RequestMapping(value = "/get-points/{user}", method = RequestMethod.GET)
    @ResponseBody
    public List<MapPointDAO> getUserPoints(@PathVariable("user") String user) {
        return positionService.getUserPoints(user);
    }

}
