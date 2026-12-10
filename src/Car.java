public interface Car extends Movable{
    void gas(double amount);
    void brake(double amount);
    void startEngine();
    void stopEngine();
    double getX();
    double getY();
    int getDirection();
    String getModelName();

}
