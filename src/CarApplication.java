// The application only creates the objects, connects Model, View and
// Controller, and starts the program. It does not touch their internals.
void main() {
    // Model
    World world = new World(700, 500);

    // "Add car" creates a random Volvo240 or Saab95 (Factory Method).
    CarFactory addCarFactory = new RandomCarFactory(new Volvo240Factory(), new Saab95Factory());

    // Controller
    CarController cc = new CarController(world, addCarFactory);

    // Starting cars
    world.addCar(new Volvo240Factory().createCar());
    world.addCar(new Saab95Factory().createCar());

    // View, registered as an observer of the model (Observer pattern)
    CarView view = new CarView("CarSim 1.0", cc);
    world.addObserver(view);

    cc.startTimer();
}
