public class VolvoFactory implements CarFactory {
    @Override
    public Car create(double x, double y) {
        return new Volvo240(x, y);
    }
}
