package manager.vehicle;

import model.vehicle.Bike;
import model.vehicle.Car;
import model.vehicle.Truck;
import model.vehicle.Vehicle;
import model.vehicle.VehicleType;

import java.util.HashMap;
import java.util.Map;

public class VehicleManager {

    private final Map<String,Vehicle> parkedVehicles = new HashMap<>();
    public Vehicle createVehicle(String id, VehicleType vehicleType, String color)
    {

        if(parkedVehicles.containsKey(id)) throw new RuntimeException("Vehicle Already parked!");
        Vehicle vehicle =  switch (vehicleType) {
            case CAR -> new Car(id,VehicleType.CAR,color);
            case TRUCK -> new Truck(id,VehicleType.TRUCK,color);
            case BIKE -> new Bike(id,VehicleType.BIKE,color);
            default -> throw new RuntimeException("No vehicle type matched!");
        };

        parkedVehicles.put(id,vehicle);
        return vehicle;

    }

    public void removeVehicle(String id)
    {
        parkedVehicles.remove(id);
    }


}
