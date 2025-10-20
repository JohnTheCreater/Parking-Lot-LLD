package service.fare;

import model.vehicle.VehicleType;


import java.util.Map;

public class NormalFareCalculator implements FareCalculator {

    private final Map<VehicleType, Double> farePerHour;

    public NormalFareCalculator(Map<VehicleType, Double> farePerHour) {
        this.farePerHour = farePerHour;
    }

    public double calculate(String startTime, String endTime, VehicleType vehicleType) {

        double hours = Math.ceil(findHours(startTime, endTime));
        return farePerHour.get(vehicleType) * hours;
    }

    private float findHours(String startTime, String endTime) {
        String[] parts = startTime.split(":");
        int startHour = Integer.parseInt(parts[0]);
        int startMinute = Integer.parseInt(parts[1]);
        parts = endTime.split(":");
        int endHour = Integer.parseInt(parts[0]);
        int endMinute = Integer.parseInt(parts[1]);


        if(endHour == startHour)
            return (endMinute - startMinute) / 60.0f;
        else if(endHour < startHour)
            endHour += 24;

        float hours = (60 - startMinute) / 60.0f;
        startHour++;

        hours += (endHour - startHour);
        hours += endMinute / 60.0f;

        return hours;
    }
}
