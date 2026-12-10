import java.awt.Color;

/**
 * Task 4 (Bridge): Saab95 no longer contains turbo logic itself.
 * It is simply a Car that is built with a TurboEngine.
 */
public class Saab95 extends Car {

    public Saab95() {
        super(2, new TurboEngine(125), Color.red, "Saab95");
    }
}
