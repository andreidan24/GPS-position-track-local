package ro.utcn.datastructures;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

/**
 * Created by MPT on 12/5/2017.
 */

@Entity
public class Position {

    @Id
    @GeneratedValue
    @Column(name="id")
    private long id;

    @Column(name="device")
    private String device;

    @Column(name="x")
    private double x;

    @Column(name="y")
    private double y;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getDevice() {
        return device;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
}
