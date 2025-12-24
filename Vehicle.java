package se.fifth.car;

public class Vehicle extends RentalCar {
    private boolean openSunroof;

    public Vehicle(boolean onVehicle, String fuelConsumption, boolean openSunroof){
        super(onVehicle, fuelConsumption);
        this.openSunroof = openSunroof;
    }

    @Override
    public void showRentalCar(){
        super.showRentalCar();
        System.out.println("Sunroof: " + openSunroof);
    }

    public void openSunroof(){
        if(openSunroof)
            System.out.println("Sunroof Opened");
        else
            System.out.println("This car has no sunroof");
    }
    @Override
    public String toString() {
        return "Vehicle{" +
                "onVehicle=" + isOnVehicle() +
                ", fuelConsumption='" + getFuelConsumption() + '\'' +
                ", openSunroof=" + openSunroof +
                '}';
    }

}
