/**
 * Task 4 (Bridge): an engine with a turbo that can be switched on and off.
 * Replaces the turbo logic that used to live in Saab95. Any car can now
 * get a turbo just by being given a TurboEngine.
 */
public class TurboEngine implements Engine, Turbo {
    private static final double TURBO_BOOST = 1.3;

    private final double power;
    private boolean turboOn;

    public TurboEngine(double power) {
        this.power = power;
        this.turboOn = false;
    }

    @Override
    public void setTurboOn() {
        turboOn = true;
    }

    @Override
    public void setTurboOff() {
        turboOn = false;
    }

    public boolean isTurboOn() {
        return turboOn;
    }

    @Override
    public double getPower() {
        return power;
    }

    @Override
    public double speedFactor() {
        double turbo = 1;
        if (turboOn) turbo = TURBO_BOOST;
        return power * 0.01 * turbo;
    }
}
