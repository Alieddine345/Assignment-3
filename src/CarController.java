import javax.swing.*;

/*
 * The Controller in MVC. After Task 4 it is "thin": it only translates
 * user input from the view into calls on the model (World). It has no
 * simulation logic and no longer updates the view itself, because
 * World notifies its observers (Observer pattern).
 *
 * It depends only on the CarFactory interface (Factory Method), so it
 * never needs to know which concrete car classes exist.
 */
public class CarController {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private static final int DELAY = 50;

    private final World world;
    private final CarFactory carFactory;
    private final Timer timer;

    public CarController(World world, CarFactory carFactory) {
        this.world = world;
        this.carFactory = carFactory;
        // Each tick just tells the model to advance one step.
        this.timer = new Timer(DELAY, e -> world.update());
    }

    public void startTimer() {
        timer.start();
    }

    // The view gives 0-100 (spinner); the model expects 0-1.
    // That conversion is input handling, so it stays in the controller.
    void gas(int amount) {
        world.gas(amount / 100.0);
    }

    void brake(int amount) {
        world.brake(amount / 100.0);
    }

    void startEngine() {
        world.startEngines();
    }

    void stopEngine() {
        world.stopEngines();
    }

    void turnLeft() {
        world.turnLeft();
    }

    void turnRight() {
        world.turnRight();
    }

    void turboOn() {
        world.turboOn();
    }

    void turboOff() {
        world.turboOff();
    }

    // ---------------- Task 5 ----------------

    void addCar() {
        world.addCar(carFactory.createCar());
    }

    void removeCar() {
        world.removeCar();
    }
}
