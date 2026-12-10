/** Task 4 (Factory Method): always creates a Saab95. */
public class Saab95Factory implements CarFactory {
    @Override
    public Car createCar() {
        return new Saab95();
    }
}
