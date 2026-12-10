public class CarFactory {
    public Car createVolvo(double x, double y){
        return new Volvo240(x,y);
    }
    public Car createSaab(double x, double y){
        return new Saab95(x,y);
    }
}
