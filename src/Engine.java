public abstract class Engine {
    private int speed = 0;
    public void increase(){
        System.out.println("increasing speed ...");
        setSpeed(speed+1);
    }

    public void decrease(){
        System.out.println("decreasing speed ...");
        setSpeed(speed-1);
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
