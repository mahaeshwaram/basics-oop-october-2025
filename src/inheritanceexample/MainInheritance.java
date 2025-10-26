package inheritanceexample;

public class MainInheritance {
    public static void main(String[] args) {
        System.out.println("-------Vehicle parent class-------");
        Vehicle vehicle = new Vehicle();
        vehicle.start();
        vehicle.fuel();
        vehicle.stop();

        System.out.println("-------Air Vehicle class-------");
        AirVehicle airVehicle = new AirVehicle();
        airVehicle.travelOnAir();
        airVehicle.start();
        airVehicle.fuel();
        airVehicle.stop();

        System.out.println("-------Land Vehicle class-------");
        LandVehicle landVehicle = new LandVehicle();
        landVehicle.travelOnLand();
        landVehicle.start();
        landVehicle.fuel();
        landVehicle.stop();

        System.out.println("-------Water Vehicle class-------");
        WaterVehicle waterVehicle = new WaterVehicle();
        waterVehicle.travelOnWater();
        waterVehicle.start();
        waterVehicle.fuel();
        waterVehicle.stop();
    }
}
