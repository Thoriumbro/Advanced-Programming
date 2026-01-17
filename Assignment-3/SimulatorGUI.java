import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import vehicles.*;
import interfaces.FuelConsumable_Interface;

public class SimulatorGUI extends JFrame {

    private FleetManager manager;
    private List<VehicleThread> threads = new ArrayList<>();

    private JTextArea displayArea;
    private JButton startBtn, pauseBtn, resumeBtn, stopBtn, refuelBtn, syncBtn;

    private JLabel distanceLabel;
    private javax.swing.Timer uiTimer;

    private boolean syncOn = false;

    public SimulatorGUI(FleetManager manager) {
        this.manager = manager;
        setupFrame();
        setupTopBar();
        setupDisplay();
        setupButtons();
        setupActions();
        uiTimer = new javax.swing.Timer(700, e -> refreshUI());
        uiTimer.start();
    }

    private void setupFrame() {
        setTitle("Fleet Highway Simulator");
        setSize(750, 550);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void setupTopBar() {
        JPanel topPanel = new JPanel();
        topPanel.setBackground(Color.BLACK);
        topPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));

        distanceLabel = new JLabel("Highway Distance: 0Km");
        distanceLabel.setForeground(Color.WHITE);
        distanceLabel.setFont(new Font("Segoe UI Emoji", Font.BOLD, 26));

        topPanel.add(distanceLabel);
        add(topPanel, BorderLayout.NORTH);
    }

    private void setupDisplay() {
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setBackground(Color.BLACK);
        displayArea.setForeground(Color.WHITE);
        displayArea.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));

        JScrollPane pane = new JScrollPane(displayArea);
        pane.setBorder(BorderFactory.createEmptyBorder());
        add(pane, BorderLayout.CENTER);
    }

    private void setupButtons() {
        JPanel panel = new JPanel();
        panel.setBackground(Color.BLACK);
        panel.setLayout(new GridLayout(1, 6, 12, 0));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        startBtn = makeButton("Start", Color.GREEN);
        pauseBtn = makeButton("Pause", Color.YELLOW);
        resumeBtn = makeButton("Resume", Color.CYAN);
        stopBtn = makeButton("Stop", Color.RED);
        refuelBtn = makeButton("Refuel", Color.MAGENTA);
        syncBtn = makeButton("Sync OFF", Color.LIGHT_GRAY);

        panel.add(startBtn);
        panel.add(pauseBtn);
        panel.add(resumeBtn);
        panel.add(stopBtn);
        panel.add(refuelBtn);
        panel.add(syncBtn);

        add(panel, BorderLayout.SOUTH);
    }

    private JButton makeButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.BLACK);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setFocusPainted(false);
        return btn;
    }

    private void setupActions() {
        startBtn.addActionListener(e -> startSimulation());
        pauseBtn.addActionListener(e -> pauseSimulation());
        resumeBtn.addActionListener(e -> resumeSimulation());
        stopBtn.addActionListener(e -> stopSimulation());
        refuelBtn.addActionListener(e -> refuelAll());
        syncBtn.addActionListener(e -> toggleSync());
    }

    private void toggleSync() {
        syncOn = !syncOn;
        TotalDistance.setSync(syncOn);
        syncBtn.setText(syncOn ? "Sync ON" : "Sync OFF");
        syncBtn.setBackground(syncOn ? Color.GREEN : Color.LIGHT_GRAY);
    }

    private void startSimulation() {
        threads.clear();
        TotalDistance.reset();
        for (Vehicle v : manager.getVehicles()) {
            VehicleThread vt = new VehicleThread(v);
            threads.add(vt);
            vt.start();
        }
    }

    private void pauseSimulation() {
        for (VehicleThread vt : threads) vt.pauseVehicle();
    }

    private void resumeSimulation() {
        for (VehicleThread vt : threads) vt.resumeVehicle();
    }

    private void stopSimulation() {
        for (VehicleThread vt : threads) vt.stopVehicle();
    }

    private void refuelAll() {
        for (Vehicle v : manager.getVehicles()) {
            if (v instanceof FuelConsumable_Interface fuel) {
                try { fuel.refuel(10.0); } catch (Exception ignored) {}
            }
        }
        resumeSimulation();
    }

    private void refreshUI() {
        distanceLabel.setForeground(Color.CYAN);
        distanceLabel.setText("Highway Distance: " + TotalDistance.get() + " Km");

        StringBuilder sb = new StringBuilder("\n");

        for (Vehicle v : manager.getVehicles()) {
            String icon;

            if (v instanceof Car) icon = " 🚗";
            else if (v instanceof Truck) icon = " 🚚";
            else if (v instanceof Bus) icon = " 🚌";
            else if (v instanceof Airplane) icon = " ✈️";
            else icon = " 🚢";

            sb.append(" ").append(icon).append("  ").append(v.getModel()).append("\n   Mileage: ").append(String.format("%.2f", v.getCurrentMileage()));

            if (v instanceof FuelConsumable_Interface fuel) {
                try {
                    sb.append(" | Fuel: ")
                    .append(String.format("%.2f", fuel.getFuelLevel()));
                } catch (Exception e) {
                    sb.append(" | Fuel: ERR");
                }
            }

            sb.append("\n\n");
        }

        displayArea.setText(sb.toString());
    }
}
