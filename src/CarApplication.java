import java.util.List;

void main() {
    // The delay (ms) corresponds to 20 updates/second (hz)
    final int delay = 50;

    Bounds bounds = new Bounds(CarView.X, CarView.Y - 240);

    CarFactory volvoFactory = new VolvoFactory();
    CarFactory saabFactory = new SaabFactory();
    // "Add car" adds a random car; pass volvoFactory or saabFactory instead to add a given car
    CarFactory addCarFactory = new RandomCarFactory(List.of(volvoFactory, saabFactory));

    Simulation simulation = new Simulation(bounds, addCarFactory);
    simulation.addCar(volvoFactory.create(250, 250));
    simulation.addCar(saabFactory.create(450, 250));

    CarController controller = new CarController(simulation);

    DrawPanel drawPanel = new DrawPanel(bounds.getWidth(), bounds.getHeight(), simulation, new FileImageLoader());
    simulation.addListener(drawPanel);

    new CarView("CarSim 1.0", controller, drawPanel);

    GameLoop loop = new GameLoop(simulation, delay);
    loop.start();
}
