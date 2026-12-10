import java.util.Random;

public class CarFactory {

    private final Random random = new Random();

    public Car createVolvo(double x, double y){
        return new Volvo240(x,y);
    }
    public Car createSaab(double x, double y){
        return new Saab95(x,y);
    }

    public Car createRandomCar(double x, double y){
        if (random.nextBoolean()){
            return createVolvo(x, y);
        }
        else{
            return createSaab(x, y);
        }
    }
}
