import java.util.ArrayList;
import java.util.List;

public class Simulation {
    private static final int carWidth = 100;
    private static final int carHeight = 60;
    private static final int MAX_CARS = 10;
    private final ArrayList<Car> cars = new ArrayList<>();
    private final Bounds bounds;

    public Simulation(Bounds bounds) {
        this.bounds = bounds;
    }

    public void gas(double amount) {
        for (Car car : cars) {
            car.gas(amount);
        }
    }

    public void brake(double amount) {
        for (Car car : cars) {
            car.brake(amount);
        }
    }

    public void turnRight() {
        for (Car car : cars) {
            car.turnRight();
        }
    }

    public void turnLeft() {
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    public void startEngine() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    public void stopEngine() {
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    public void turboOn() {
        for (Car car : cars) {
            if (car instanceof Turbo) {
                ((Turbo) car).setTurboOn();
            }
        }
    }

    public void turboOff() {
        for (Car car : cars) {
            if (car instanceof Turbo) {
                ((Turbo) car).setTurboOff();
            }
        }
    }

    public void step() {
        for (Car car : cars) {
            car.move();
            int borderX = bounds.getWidth() - carWidth;
            int borderY = bounds.getHeight() - carHeight;
            if ((car.getX() > borderX && car.getDirection() == 1) || (car.getY() > borderY && car.getDirection() == 0) || (car.getX() < 0 && car.getDirection() == 3) || (car.getY() < 0 && car.getDirection() == 2)) {
                car.stopEngine();
                car.turnLeft();
                car.turnLeft();
                car.startEngine();
            }

        }
        for (SimulationListener listener : listeners) {
            listener.modelChanged();
        }
    }

    public void addCar(Car car) {
        if (cars.size() < MAX_CARS) {
            cars.add(car);
        }
    }

    public void removeCar(){
        if (!cars.isEmpty()){
            cars.remove(cars.size() - 1);
        }
    }

    public List<Car> getCars(){
        return List.copyOf(cars);
    }

    private final List<SimulationListener> listeners = new ArrayList<>();

    public void addListener(SimulationListener listener){
        listeners.add(listener);
    }
}