public interface Car extends Movable, CarState {
    void gas(double amount);
    void brake(double amount);
    void startEngine();
    void stopEngine();
}
