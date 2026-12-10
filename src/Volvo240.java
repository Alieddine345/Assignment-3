import java.awt.Color;

/**
 * Task 4 (Bridge): Volvo240 no longer computes its own speed factor.
 * It is simply a Car that is built with a StandardEngine (trim 1.25).
 */
public class Volvo240 extends Car {

    private static final double TRIM_FACTOR = 1.25;

    public Volvo240() {
        super(4, new StandardEngine(100, TRIM_FACTOR), Color.black, "Volvo240");
    }
}
