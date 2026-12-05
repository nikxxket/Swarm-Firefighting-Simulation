import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Swarm {
    List<UAV> drones = new ArrayList<>();

    public void addDrone(UAV drone) {
        drones.add(drone);
    }

    public void update(List<Fire> fires) {
        for (UAV drone : drones) {
            drone.update(fires);
        }
    }

    public void draw(Graphics2D g2d) {
        for (UAV drone : drones) {
            drone.draw(g2d);
        }
    }
}