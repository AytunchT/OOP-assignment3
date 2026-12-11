public class SaabFactory implements CarFactory {
    @Override
    public Car create(double x, double y) {
        return new Saab95(x, y);
    }
}
