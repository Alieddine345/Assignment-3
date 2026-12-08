import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());

    // The frame that represents this instance View of the MVC pattern
    CarView frame;
    // TODO A list of cars, modify if needed
    private World world;
    public CarController(World world) {
        this.world = world;
    }

    public void startTimer() {
        this.timer.start();
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            world.update();
            for (Car car : world.getCars()) {


                int x = (int) Math.round(car.getX());
                int y = (int) Math.round(car.getY());
                if (car instanceof Saab95) {
                    frame.drawPanel.moveSaab(x, y);
                } else {
                    frame.drawPanel.moveit(x, y);
                }
                // repaint() calls the paintComponent method of the panel
                frame.drawPanel.revalidate();
                frame.drawPanel.repaint();
            }

        }
    }

    void gas(int amount) {

        double gas = ((double) amount) / 100;
        for (Car car : world.getCars()) {
            car.gas(gas);
        }

    }

    void brake(int amount) {

        double brake = ((double) amount) / 100;
        for (Car car : world.getCars()) {
            car.brake(brake);
        }

    }

    void startEngine() {
        for (Car car : world.getCars()) {
            car.startEngine();
        }
    }

    void stopEngine() {
        for (Car car : world.getCars()) {
            car.stopEngine();
        }
    }
    void turnLeft() {
        for (Car car : world.getCars()) {
            car.turnLeft();
        }
    }

    void turnRight() {
        for (Car car : world.getCars()) {
            car.turnRight();
        }
    }


    void turboOn() {
        for (Car car : world.getCars()) {
            if (car instanceof Turbo) {
                ((Turbo) car).setTurboOn();
            }
        }
    }


    void turboOff() {
        for (Car car : world.getCars()) {
            if (car instanceof Turbo) {
                ((Turbo) car).setTurboOff();
            }
        }
    }

}