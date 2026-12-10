import java.util.List;
import java.util.Random;

/**
 * Task 4/5 (Factory Method): creates a random car by picking one of the
 * factories it was given. Used by the "Add car" button. To make new
 * models appear randomly, pass in one more factory; this class itself
 * never changes.
 */
public class RandomCarFactory implements CarFactory {
    private final List<CarFactory> factories;
    private final Random random = new Random();

    public RandomCarFactory(CarFactory... factories) {
        if (factories.length == 0)
            throw new IllegalArgumentException("RandomCarFactory needs at least one factory");
        this.factories = List.of(factories);
    }

    @Override
    public Car createCar() {
        CarFactory chosen = factories.get(random.nextInt(factories.size()));
        return chosen.createCar();
    }
}
