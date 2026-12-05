import javax.swing.*;
import java.awt.*;

public class ForestFireSimulation extends JFrame {

    public ForestFireSimulation() {
        setTitle("Симуляция тушения лесных пожаров роями БПЛА");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        SimulationPanel panel = new SimulationPanel();
        add(panel, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel();
        JButton addFireBtn = new JButton("Добавить очаг");
        addFireBtn.addActionListener(e -> panel.addFire());
        controlPanel.add(addFireBtn);
        add(controlPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);

        Timer timer = new Timer(30, panel); // ~33 FPS
        timer.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new ForestFireSimulation().setVisible(true);
        });
    }
}