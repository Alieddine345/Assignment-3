import java.awt.*;
import java.awt.image.BufferedImage;
import javax.swing.*;
import java.util.List;
import java.util.ArrayList;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel {
    private final ImageLoader loader = new ImageLoader();
    // Just a single image, TODO: Generalize
    private List<Car> cars = new ArrayList<>();
    // TODO: Make this general for all cars
    public void updateCars(List<Car> cars) {
        this.cars = List.copyOf(cars);
    }

    // Initializes the panel and reads the images
    public DrawPanel(int x, int y) {
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
        // Print an error message in case file is not found with a try/catch block

    }

    // This method is called each time the panel updates/refreshes/repaints itself
    // TODO: Change to suit your needs.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Car car : cars) {
            BufferedImage image = loader.getImage(car.getModelName());

            int x = (int) Math.round(car.getX());
            int y = (int) Math.round(car.getY());

            if (image != null) {
                g.drawImage(image, x, y, null);
            }
        }
    }
}