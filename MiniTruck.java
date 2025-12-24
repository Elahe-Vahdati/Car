package se.fifth.car;

public class MiniTruck extends RentalCar {
    private boolean loadCargo;

    public MiniTruck(boolean onVehicle, String fuelConsumption, boolean loadCargo){
        super(onVehicle, fuelConsumption);
        this.loadCargo = loadCargo;
    }


    @Override
    public void showRentalCar(){
        super.showRentalCar();
        System.out.println("loadCargo: " + loadCargo);
    }

    public void loadCargo(double weight){
        if(weight <= 1000){
            System.out.println("Cargo Loaded Successfully");
        } else {
            System.out.println("Weight is too much");
        }
    }
    @Override
    public String toString() {
        return "MiniTruck{" +
                "onVehicle=" + isOnVehicle() +
                ", fuelConsumption='" + getFuelConsumption() + '\'' +
                ", loadCargo=" + loadCargo +
                '}';
    }


}
