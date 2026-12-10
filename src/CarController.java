import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());

    // The frame that represents this instance View of the MVC pattern
    CarView frame;

    Simulation simulation;
    CarFactory factory;

    public void startTimer() {
        this.timer.start();
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images.
     */
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            simulation.step();
        }

    }

    void addCar() {
        int n = simulation.getCars().size();
        simulation.addCar(factory.createRandomCar(50 + n * 70, 50));
    }

    void gas(int amount) { simulation.gas(amount / 100.0); }
    void brake(int amount) { simulation.brake(amount / 100.0); }
    void turnRight() { simulation.turnRight(); }
    void turnLeft() { simulation.turnLeft(); }
    void startEngine() { simulation.startEngine(); }
    void stopEngine() { simulation.stopEngine(); }
    void turboOn() { simulation.turboOn(); }
    void turboOff() {
        simulation.turboOff();
            }
    void removeCar() { simulation.removeCar(); }
}
