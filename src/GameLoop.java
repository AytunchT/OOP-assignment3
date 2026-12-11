import javax.swing.*;

// Steps the simulation at a fixed rate.
public class GameLoop {
    private final Timer timer;

    public GameLoop(SimulationCommands simulation, int delay) {
        timer = new Timer(delay, e -> simulation.step());
    }

    public void start() {
        timer.start();
    }

    public void stop() {
        timer.stop();
    }
}
