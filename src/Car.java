import static java.lang.Math.max;
import static java.lang.Math.min;

public class Car {
    private Engine engine;
    private int internalCarSpeed = 0;

    public void start(){
        System.out.println("starting the engine ...");
        setInternalCarSpeed(0);
    }

    public void stop(){
        while (getInternalCarSpeed() != 0){
            brake();
        }
        System.out.println("Car stopped.");
    }

    public void accelerate(){
        setInternalCarSpeed(min(getInternalCarSpeed()+20, 200));
        System.out.println("accelerating ...");
        System.out.println("Car Speed: " + Integer.toString(getInternalCarSpeed()));
    }

    public void brake(){
        setInternalCarSpeed(max(getInternalCarSpeed()-20, 0));
        System.out.println("pressing brakes ...");
        System.out.println("Car Speed: " + Integer.toString(getInternalCarSpeed()));
    }

    private void adviseEngine(int internalSpeed){
        if (engine != null){
            engine.setSpeed(internalSpeed);
        }
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public Engine getEngine() {
        return engine;
    }

    public int getInternalCarSpeed() {
        return internalCarSpeed;
    }

    public void setInternalCarSpeed(int internalCarSpeed) {
        this.internalCarSpeed = internalCarSpeed;
        adviseEngine(getInternalCarSpeed());
    }
}
