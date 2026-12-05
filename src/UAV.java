import java.awt.*;
import java.util.List;

public class UAV {
    double x, y;
    double dx, dy;
    double maxSpeed = 2.5;
    double sensorRange = 80;
    double payload = 100;
    double dischargeRate = 0.8;
    Fire target;
    Point base;

    int refuelTimer = 0;
    final int REFUEL_TIME = 60; // 60 кадров * 30мс = 2 секунды

    public UAV(double x, double y, Point base) {
        this.x = x;
        this.y = y;
        this.base = base;
        this.dx = 0;
        this.dy = 0;
    }

    public void update(List<Fire> fires) {
        if (target != null && target.isExtinguished()) {
            target = null;
        }

        if (target == null) {
            if (payload <= 0) {
                moveTo(base.x, base.y);
                if (Math.hypot(base.x - x, base.y - y) < 20) {
                    refuelTimer++;
                    if (refuelTimer >= REFUEL_TIME) {
                        payload = 100;
                        refuelTimer = 0;
                    }
                }
            } else {
                if (Math.random() < 0.05) {
                    dx = (Math.random() - 0.5) * maxSpeed * 2;
                    dy = (Math.random() - 0.5) * maxSpeed * 2;
                }
                x += dx;
                y += dy;

                if (x < 20 || x > 980) dx *= -1;
                if (y < 20 || y > 680) dy *= -1;

                for (Fire fire : fires) {
                    if (!fire.isExtinguished() && Math.hypot(fire.x - x, fire.y - y) < sensorRange) {
                        target = fire;
                        break;
                    }
                }
            }
        } else {
            moveTo(target.x, target.y);
            if (Math.hypot(target.x - x, target.y - y) < 20 && payload > 0) {
                target.extinguish(dischargeRate);
                payload -= dischargeRate;
                if (payload <= 0) {
                    target = null;
                }
            }
        }
    }

    private void moveTo(double tx, double ty) {
        double angle = Math.atan2(ty - y, tx - x);
        x += Math.cos(angle) * maxSpeed;
        y += Math.sin(angle) * maxSpeed;
    }

    public void draw(Graphics2D g2d) {
        if (target != null) {
            g2d.setColor(new Color(255, 0, 0, 30));
            g2d.drawOval((int) (x - sensorRange), (int) (y - sensorRange), (int) (sensorRange * 2), (int) (sensorRange * 2));
        }

        g2d.setColor(Color.LIGHT_GRAY);
        g2d.fillRect((int) x - 5, (int) y - 12, 10, 3);
        g2d.setColor(Color.BLUE);
        int waterWidth = (int) ((payload / 100.0) * 10);
        g2d.fillRect((int) x - 5, (int) y - 12, waterWidth, 3);

        g2d.setColor(payload > 0 ? Color.CYAN : Color.GRAY);
        g2d.fillOval((int) x - 5, (int) y - 5, 10, 10);
        g2d.setColor(Color.BLACK);
        g2d.drawOval((int) x - 5, (int) y - 5, 10, 10);

        if (target != null && payload > 0 && Math.hypot(target.x - x, target.y - y) < 20) {
            g2d.setColor(new Color(0, 191, 255, 200));
            g2d.setStroke(new BasicStroke(2));
            g2d.drawLine((int) x, (int) y, (int) target.x, (int) target.y);
        }
    }
}