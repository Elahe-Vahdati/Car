package se.fifth.car;

public class RentalCar {
    private boolean onVehicle;
    private String fuelConsumption;

    public RentalCar(boolean onVehicle, String fuelConsumption){
        this.onVehicle = onVehicle;
        this.fuelConsumption = fuelConsumption;
    }

    public boolean isOnVehicle() {
        return onVehicle;
    }

    public void setOnVehicle(boolean onVehicle) {
        this.onVehicle = onVehicle;
    }

    public String getFuelConsumption(){
        return fuelConsumption;
    }

    public void setFuelConsumption(String fuelConsumption){
        this.fuelConsumption = fuelConsumption;
    }

    public void showRentalCar(){
        System.out.println("OnVehicle: " + onVehicle + ", fuelConsumption: " + fuelConsumption);
    }
    public void loadCargo(double weight){
        System.out.println("This vehicle cannot load cargo");
    }
    @Override
    public String toString() {
        return "RentalCar{" +
                "onVehicle=" + onVehicle +
                ", fuelConsumption='" + fuelConsumption + '\'' +
                '}';
    }


}
