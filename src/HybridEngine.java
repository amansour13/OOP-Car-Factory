public class HybridEngine extends Engine implements IGas, IElectric{
    private Engine gasEngine = new GasEngine();
    private Engine electricEngine = new ElectricEngine();
    private Engine currentEngine;
    @Override
    public void setSpeed(int speed) {
        if (speed < 50){
            if (currentEngine != electricEngine){
                currentEngine = electricEngine;
                System.out.println("switching to electric engine ...");
            }
        }else {
            if (currentEngine != gasEngine){
                currentEngine = gasEngine;
                System.out.println("switching to gas engine ...");
            }
        }

        currentEngine.setSpeed(speed);
    }
}
