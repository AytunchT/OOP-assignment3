import java.util.ArrayList;
import java.util.List;

public class Simulation implements SimulationCommands, SimulationState {
    private static final int carWidth = 100;
    private static final int carHeight = 60;
    private static final int MAX_CARS = 10;
    private final List<Car> cars = new ArrayList<>();
    private final List<SimulationListener> listeners = new ArrayList<>();
    private final Bounds bounds;
    private final CarFactory carFactory;

    public Simulation(Bounds bounds, CarFactory carFactory) {
        this.bounds = bounds;
        this.carFactory = carFactory;
    }

    @Override
    public void gas(double amount) {
        for (Car car : cars) {
            car.gas(amount);
        }
    }

    @Override
    public void brake(double amount) {
        for (Car car : cars) {
            car.brake(amount);
        }
    }

    @Override
    public void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    @Override
    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    @Override
    public void startEngine() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    @Override
    public void stopEngine() {
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    @Override
    public void turboOn() {
        for (Car car : cars) {
            if (car instanceof Turbo) {
                ((Turbo) car).setTurboOn();
            }
        }
    }

    @Override
    public void turboOff() {
        for (Car car : cars) {
            if (car instanceof Turbo) {
                ((Turbo) car).setTurboOff();
            }
        }
    }

    @Override
    public void step() {
        int borderX = bounds.getWidth() - carWidth;
        int borderY = bounds.getHeight() - carHeight;
        for (Car car : cars) {
            car.move();
            if ((car.getX() > borderX && car.getDirection() == 1) || (car.getY() > borderY && car.getDirection() == 0) || (car.getX() < 0 && car.getDirection() == 3) || (car.getY() < 0 && car.getDirection() == 2)) {
                car.stopEngine();
                car.turnLeft();
                car.turnLeft();
                car.startEngine();
            }
        }
        notifyListeners();
    }

    // Adds a car made by the simulation's factory, next to the cars already there
    @Override
    public boolean addCar() {
        return addCar(carFactory.create(50 + cars.size() * 70, 50));
    }

    public boolean addCar(Car car) {
        if (cars.size() >= MAX_CARS) {
            return false;
        }
        cars.add(car);
        notifyListeners();
        return true;
    }

    // Removes the car that was added last
    @Override
    public boolean removeCar() {
        if (cars.isEmpty()) {
            return false;
        }
        cars.remove(cars.size() - 1);
        notifyListeners();
        return true;
    }

    @Override
    public List<CarState> getCars() {
        return List.copyOf(cars);
    }

    @Override
    public Bounds getBounds() {
        return bounds;
    }

    public void addListener(SimulationListener listener) {
        listeners.add(listener);
    }

    private void notifyListeners() {
        for (SimulationListener listener : listeners) {
            listener.modelChanged();
        }
    }
}
