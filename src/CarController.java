/*
 * This class represents the Controller part in the MVC pattern.
 * It turns user input from the view into commands on the model.
 */

public class CarController implements UserActions {
    private final SimulationCommands simulation;

    public CarController(SimulationCommands simulation) {
        this.simulation = simulation;
    }

    @Override
    public void onGas(int amount) { simulation.gas(amount / 100.0); }

    @Override
    public void onBrake(int amount) { simulation.brake(amount / 100.0); }

    @Override
    public void onTurnLeft() { simulation.turnLeft(); }

    @Override
    public void onTurnRight() { simulation.turnRight(); }

    @Override
    public void onStartAll() { simulation.startEngine(); }

    @Override
    public void onStopAll() { simulation.stopEngine(); }

    @Override
    public void onTurboOn() { simulation.turboOn(); }

    @Override
    public void onTurboOff() { simulation.turboOff(); }

    @Override
    public void onAddCar() { simulation.addCar(); }

    @Override
    public void onRemoveCar() { simulation.removeCar(); }
}
