import java.util.List;
import java.util.ArrayList;

/**
 * The Model in MVC. Owns all cars and all simulation logic.
 *
 * Task 4 (MVC): the operations on all cars (gas, brake, turn, engine,
 * turbo) were moved here from CarController, so the controller is thin.
 *
 * Task 4 (Observer): World keeps a list of CarDisplay observers and
 * notifies them every time its state changes. The controller no longer
 * has to update the view by hand, and more views can be added without
 * changing the controller.
 *
 * Task 5: World enforces the maximum number of cars.
 */
public class World {
    public static final int MAX_CARS = 10;

    private final int width;
    private final int height;
    private final List<Car> cars;
    private final List<CarDisplay> observers;

    public World(int width, int height) {
        this.width = width;
        this.height = height;
        this.cars = new ArrayList<>();
        this.observers = new ArrayList<>();
    }

    // ---------------- Simulation step ----------------

    public void update() {
        for (Car car : cars) {
            if (isHeadingOutOfBounds(car)) {
                car.stopEngine();
                car.turnLeft();
                car.turnLeft();
                car.startEngine();
            }
            car.move();
        }
        notifyObservers();
    }

    private boolean isHeadingOutOfBounds(Car car) {
        return (car.getX() > width && car.getFacingDirection() == Direction.EAST)
                || (car.getX() < 0 && car.getFacingDirection() == Direction.WEST)
                || (car.getY() > height && car.getFacingDirection() == Direction.SOUTH)
                || (car.getY() < 0 && car.getFacingDirection() == Direction.NORTH);
    }

    // ---------------- Managing cars (Task 5) ----------------

    /**
     * Adds a car in its own lane. Has no effect if the world is full.
     * @return true if the car was added
     */
    public boolean addCar(Car car) {
        if (cars.size() >= MAX_CARS) return false;
        double laneHeight = (double) height / (MAX_CARS - 1);
        car.setPosition(0, cars.size() * laneHeight);
        cars.add(car);
        notifyObservers();
        return true;
    }

    /**
     * Removes the most recently added car. Has no effect if there are no cars.
     * @return true if a car was removed
     */
    public boolean removeCar() {
        if (cars.isEmpty()) return false;
        cars.remove(cars.size() - 1);
        notifyObservers();
        return true;
    }

    public List<Car> getCars() {
        return List.copyOf(cars);
    }

    // ---------------- Operations on all cars (moved from CarController) ----------------

    public void gas(double amount) {
        for (Car car : cars) car.gas(amount);
    }

    public void brake(double amount) {
        for (Car car : cars) car.brake(amount);
    }

    public void startEngines() {
        for (Car car : cars) car.startEngine();
    }

    public void stopEngines() {
        for (Car car : cars) car.stopEngine();
    }

    public void turnLeft() {
        for (Car car : cars) car.turnLeft();
    }

    public void turnRight() {
        for (Car car : cars) car.turnRight();
    }

    public void turboOn() {
        for (Car car : cars) {
            if (car.getEngine() instanceof Turbo turbo) turbo.setTurboOn();
        }
    }

    public void turboOff() {
        for (Car car : cars) {
            if (car.getEngine() instanceof Turbo turbo) turbo.setTurboOff();
        }
    }

    // ---------------- Observer ----------------

    public void addObserver(CarDisplay observer) {
        observers.add(observer);
    }

    public void removeObserver(CarDisplay observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        List<Car> snapshot = getCars();
        for (CarDisplay observer : observers) observer.update(snapshot);
    }
}
