void main() {
    // Instance of this class
    CarController cc = new CarController();
    CarFactory factory = new CarFactory();

    Bounds bounds = new Bounds(CarView.X, CarView.Y - 240);
    Simulation simulation = new Simulation(bounds);

    // xMax = 700, yMax = 500
    simulation.addCar(factory.createVolvo(250, 250));
    simulation.addCar(factory.createSaab(450, 250));

    cc.simulation = simulation;
    cc.factory = factory;
    // Start a new view and send a reference to the controller
    cc.frame = new CarView("CarSim 1.0", cc);
    cc.frame.drawPanel.setSimulation(simulation);
    simulation.addListener(cc.frame.drawPanel);
    cc.startTimer();
}