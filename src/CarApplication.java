void main() {
    // Instance of this class
    CarController cc = new CarController();
    CarFactory factory = new CarFactory();

    // TODO uncomment, and adapt if necessary
    // xMax = 700, yMax = 500
    Bounds bounds = new Bounds(CarView.X, CarView.Y - 240);
    Simulation simulation = new Simulation(bounds);

    simulation.addCar(factory.createVolvo(250, 250));
    simulation.addCar(factory.createSaab(450, 250));

    cc.simulation = simulation;
    // Start a new view and send a reference to the controller
    cc.frame = new CarView("CarSim 1.0", cc);
    cc.frame.drawPanel.setSimulation(simulation);
    simulation.addListener(cc.frame.drawPanel);
    cc.startTimer();
}