public class CarFactory {
    public static void main(String[] args) throws InterruptedException {
        // testing car with electric engine
        Car eCar = new Car();
        eCar.setEngine(new ElectricEngine());
        eCar.start();
        Thread.sleep(1000);
        eCar.accelerate();
        Thread.sleep(1000);
        eCar.accelerate();
        Thread.sleep(1000);
        eCar.accelerate();
        Thread.sleep(1000);
        eCar.accelerate();
        Thread.sleep(1000);
        eCar.brake();
        Thread.sleep(1000);
        eCar.brake();
        Thread.sleep(1000);
        eCar.stop();

        // testing car with gas engine
        Car gCar = new Car();
        gCar.setEngine(new GasEngine());
        gCar.start();
        Thread.sleep(1000);
        gCar.accelerate();
        Thread.sleep(1000);
        gCar.accelerate();
        Thread.sleep(1000);
        gCar.accelerate();
        Thread.sleep(1000);
        gCar.brake();
        Thread.sleep(1000);
        gCar.brake();
        Thread.sleep(1000);
        gCar.stop();

        // testing car with hybrid engine
        Car hCar = new Car();
        hCar.setEngine(new HybridEngine());
        hCar.start();
        Thread.sleep(1000);
        hCar.accelerate();
        Thread.sleep(1000);
        hCar.accelerate();
        Thread.sleep(1000);
        hCar.accelerate();
        Thread.sleep(1000);
        hCar.accelerate();
        Thread.sleep(1000);
        hCar.accelerate();
        Thread.sleep(1000);
        hCar.brake();
        Thread.sleep(1000);
        hCar.brake();
        Thread.sleep(1000);
        hCar.brake();
        Thread.sleep(1000);
        hCar.stop();

        // testing car with gas engine that will be replaced to hybrid engine after
        Car newgCar = new Car();
        newgCar.setEngine(new GasEngine());
        newgCar.start();
        Thread.sleep(1000);
        newgCar.accelerate();
        Thread.sleep(1000);
        newgCar.accelerate();
        Thread.sleep(1000);

        newgCar.setEngine(new HybridEngine());
        Thread.sleep(1000);
        newgCar.accelerate();
        Thread.sleep(1000);
        newgCar.accelerate();
        Thread.sleep(1000);
        newgCar.brake();
        Thread.sleep(1000);
        newgCar.brake();
        Thread.sleep(1000);
        newgCar.stop();
    }
}