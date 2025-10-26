package inheritanceexample;

public class WaterVehicle extends Vehicle{
    public void travelOnWater(){
        System.out.println("These vehicles travel on Water!!");
    }

    @Override
    public void stop() {
        System.out.println("water vehicle is stopped!!");
    }

    @Override
    public void start() {
        System.out.println("water vehicle is starting!!");
    }
}
