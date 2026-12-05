import java.awt.*;

public class Fire {
    double x, y;
    double a, b;
    boolean extinguished;
    double spreadRate = 0.02;

    public Fire(double x, double y) {
        this.x = x;
        this.y = y;
        this.a = 15;
        this.b = 15;
        this.extinguished = false;
    }

    public void update() {
        if (!extinguished) {
            a += spreadRate;
            b += spreadRate;
        }
    }

    public boolean isExtinguished() {
        return extinguished || (a <= 0 || b <= 0);
    }

    public void extinguish(double amount) {
        a -= amount;
        b -= amount;
        if (a <= 2 || b <= 2) {
            a = 0;
            b = 0;
            extinguished = true;
        }
    }

    public void draw(Graphics2D g2d) {
        if (extinguished) return;

        g2d.setColor(new Color(255, 69, 0, 100));
        g2d.fillOval((int) (x - a * 1.5), (int) (y - b * 1.5), (int) (a * 3), (int) (b * 3));

        g2d.setColor(new Color(255, 0, 0, 200));
        g2d.fillOval((int) (x - a), (int) (y - b), (int) (a * 2), (int) (b * 2));

        g2d.setColor(Color.YELLOW);
        g2d.fillOval((int) (x - a / 2), (int) (y - b / 2), (int) a, (int) b);
    }
}