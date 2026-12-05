import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SimulationPanel extends JPanel implements ActionListener {
    private static final int WIDTH = 1000;
    private static final int HEIGHT = 700;
    private static final int NUM_SWARMS = 3;
    private static final int DRONES_PER_SWARM = 5;
    private static final int NUM_FIRES = 4;

    private List<Swarm> swarms;
    private List<Fire> fires;
    private Point baseStation;
    private Random random;

    public SimulationPanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.WHITE);
        random = new Random();
        baseStation = new Point(WIDTH / 2, HEIGHT - 50);

        swarms = new ArrayList<>();
        fires = new ArrayList<>();

        initFires();
        initSwarms();
    }

    private void initFires() {
        for (int i = 0; i < NUM_FIRES; i++) {
            addFire();
        }
    }

    public void addFire() {
        int x = random.nextInt(WIDTH - 200) + 100;
        int y = random.nextInt(HEIGHT - 300) + 100;
        fires.add(new Fire(x, y));
    }

    private void initSwarms() {
        for (int s = 0; s < NUM_SWARMS; s++) {
            Swarm swarm = new Swarm();
            for (int d = 0; d < DRONES_PER_SWARM; d++) {
                double x = baseStation.x + (random.nextDouble() - 0.5) * 50;
                double y = baseStation.y + (random.nextDouble() - 0.5) * 50;
                swarm.addDrone(new UAV(x, y, baseStation));
            }
            swarms.add(swarm);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (Fire fire : fires) {
            fire.update();
        }

        for (Swarm swarm : swarms) {
            swarm.update(fires);
        }

        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(new Color(139, 69, 19));
        g2d.fillRect(baseStation.x - 30, baseStation.y - 15, 60, 30);
        g2d.setColor(Color.WHITE);
        g2d.drawString("База", baseStation.x - 15, baseStation.y + 5);

        for (Fire fire : fires) {
            fire.draw(g2d);
        }

        for (Swarm swarm : swarms) {
            swarm.draw(g2d);
        }

        drawHUD(g2d);
    }

    private void drawHUD(Graphics2D g2d) {
        g2d.setColor(new Color(0, 0, 0, 150));
        g2d.fillRect(10, 10, 330, 80);
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 14));

        int activeFires = 0;
        for (Fire f : fires) if (!f.isExtinguished()) activeFires++;

        int activeDrones = 0;
        for (Swarm s : swarms) {
            for (UAV u : s.drones) {
                if (u.payload > 0) activeDrones++;
            }
        }

        g2d.drawString("Активных очагов: " + activeFires + " / " + fires.size(), 20, 35);
        g2d.drawString("Дронов с водой: " + activeDrones + " / " + (NUM_SWARMS * DRONES_PER_SWARM), 20, 55);
        g2d.drawString("Дроны на базе пополняют запас воды", 20, 75);
    }
}