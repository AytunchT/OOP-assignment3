import java.util.List;
import java.util.Random;

public class RandomCarFactory implements CarFactory {
    private final List<CarFactory> factories;
    private final Random random = new Random();

    public RandomCarFactory(List<CarFactory> factories) {
        if (factories.isEmpty()) {
            throw new IllegalArgumentException("needs at least one factory");
        }
        this.factories = List.copyOf(factories);
    }

    @Override
    public Car create(double x, double y) {
        CarFactory factory = factories.get(random.nextInt(factories.size()));
        return factory.create(x, y);
    }
}
