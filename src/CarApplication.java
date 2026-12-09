void main() {
    // Instance of this class
    World world = new World(700, 500);
    CarController cc = new CarController(world);

    // TODO uncomment, and adapt if necessary
    world.addCar(new Volvo240());


    Saab95 saab = new Saab95();
    saab.setPosition(0, 200);
    world.addCar(saab);

    // Start a new view and send a reference to the controller
    cc.frame = new CarView("CarSim 1.0", cc);
    cc.startTimer();
}