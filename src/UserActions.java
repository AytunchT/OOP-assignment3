public interface UserActions {
    void onGas(int amount);
    void onBrake(int amount);
    void onTurnLeft();
    void onTurnRight();
    void onStartAll();
    void onStopAll();
    void onTurboOn();
    void onTurboOff();
    void onAddCar();
    void onRemoveCar();
}
