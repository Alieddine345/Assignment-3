/**
 * Task 4 (Bridge): the "implementor" side of the Bridge pattern.
 * Car (the abstraction) holds an Engine and delegates power and
 * acceleration behaviour to it. Car types and engine types can now
 * vary independently: a new engine does not need a new Car subclass.
 */
public interface Engine {
    double getPower();

    double speedFactor();
}
