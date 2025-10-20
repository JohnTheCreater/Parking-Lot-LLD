package model.parking_lot;

import model.vehicle.Vehicle;
import model.vehicle.VehicleType;

public class Slot {
    private final String id;
    private final VehicleType vehicleType;
    private Vehicle vehicle;

    public Slot(String id , VehicleType vehicleType)
    {
        this.id = id;
        this.vehicleType = vehicleType;

    }

    public void book(Vehicle vehicle)
    {
       this.vehicle = vehicle;
    }

    public void checkout()
    {
        this.vehicle = null;
    }

    public boolean isAvailable()
    {
        return this.vehicle == null;
    }

    public Vehicle getCurrentVehicle()
    {
        return this.vehicle;
    }


    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public String getId() {
        return id;
    }
}
