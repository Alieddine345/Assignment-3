/**
 * Task 4 (Factory Method): creates cars. The controller only depends on
 * this interface, so it never needs to know which concrete car class
 * it is creating. Adding a new car model only means adding a new
 * factory, without changing the controller.
 */
public interface CarFactory {
    Car createCar();
}
