import java.util.List;
import java.util.ArrayList;

public class World {
    private int width;
    private int height;
    private List<Car> cars;

    public World(int width, int height) {
        this.width = width;
        this.height = height;
        this.cars = new ArrayList<>();
    }

    public void update() {
        for (Car car : cars) {

            if ((car.getX() > width && car.getFacingDirection() == Direction.EAST)
                    || (car.getX() < 0 && car.getFacingDirection() == Direction.WEST)
                    || (car.getY() > height && car.getFacingDirection() == Direction.SOUTH)
                    || (car.getY() < 0 && car.getFacingDirection() == Direction.NORTH)) {

                car.stopEngine();

                for (int i = 0; i < 2; i++) {
                    car.turnLeft();
                }

                car.startEngine();
            }

            car.move();
        }
    }
    public void addCar(Car car) {
        cars.add(car);
    }

    public List<Car> getCars() {
        return List.copyOf(cars);
    }


}