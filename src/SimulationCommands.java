public interface SimulationCommands {
    void step();
    void gas(double amount);
    void brake(double amount);
    void turnLeft();
    void turnRight();
    void startEngine();
    void stopEngine();
    void turboOn();
    void turboOff();
    boolean addCar();
    boolean removeCar();
}
