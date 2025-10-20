package service.fare;

import model.vehicle.VehicleType;

public interface FareCalculator {

    double calculate(String startTime, String endTime, VehicleType vehicleType);
}
