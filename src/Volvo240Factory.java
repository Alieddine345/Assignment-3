/** Task 4 (Factory Method): always creates a Volvo240. */
public class Volvo240Factory implements CarFactory {
    @Override
    public Car createCar() {
        return new Volvo240();
    }
}
