/**
 * Task 4 (Bridge): an ordinary engine with a fixed trim factor.
 * Replaces the speedFactor() logic that used to live in Volvo240.
 */
public class StandardEngine implements Engine {
    private final double power;
    private final double trimFactor;

    public StandardEngine(double power, double trimFactor) {
        this.power = power;
        this.trimFactor = trimFactor;
    }

    @Override
    public double getPower() {
        return power;
    }

    @Override
    public double speedFactor() {
        return power * 0.01 * trimFactor;
    }
}
