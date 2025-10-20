package model.vehicle;

public abstract class Vehicle {

    private final String id;
    private final VehicleType vehicleType;
    private final String color;

    public Vehicle(String id,VehicleType vehicleType,String color)
    {
        this.id = id;
        this.vehicleType = vehicleType;
        this.color = color;
    }

    public String getId() {
        return this.id;
    }


    public VehicleType getVehicleType() {
        return this.vehicleType;
    }

    public String getColor() {
        return color;
    }
}
