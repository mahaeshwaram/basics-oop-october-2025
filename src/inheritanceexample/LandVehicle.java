package inheritanceexample;

public class LandVehicle extends Vehicle{
    @Override
    public void start(){
        System.out.println("LandVehicle has started!!");
    }

    @Override
    public void fuel(){
        System.out.println("LandVehicle needs fuel, navigate to a nearest Gas Station!!");
    }
    @Override
    public void stop(){
        System.out.println("LandVehicle has stopped!!");
    }
    public void travelOnLand(){
        System.out.println("These vehicles travel in Land!!");
    }
}
