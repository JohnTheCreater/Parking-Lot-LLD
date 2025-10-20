package controller;


import model.parking_lot.Ticket;
import model.vehicle.VehicleType;
import service.ParkingLot;
import service.fare.NormalFareCalculator;

import java.util.*;

public class Controller {

    private final Scanner scanner;
    private ParkingLot parkingLot;

    public Controller(Scanner scanner) {
        this.scanner = scanner;

        initializeParkingLot();
    }

    public void start() {

        do {
            System.out.println("Menu :");
            System.out.println("1.park");
            System.out.println("2.unpark");
            System.out.println("3.display");
            System.out.println("4.search");
            System.out.println("5.exit");
            int option = scanner.nextInt();
            scanner.nextLine();
            switch (option) {
                case 1:
                    handleParking();
                    break;
                case 2:
                    handleUnparking();
                    break;
                case 3:
                    handleDisplay();
                    break;
                case 4:
                    handleSearch();
                    break;
                case 5:
                    return;

            }
        } while (true);

    }

    private void handleSearch() {
        do {
            try
            {

                String vehicleId = scanner.nextLine();
                parkingLot.searchAndPrint(vehicleId);
                return;
            }
            catch (Exception e)
            {
                System.out.println(e.getMessage());
            }

        }while (true);


    }

    private void handleDisplay() {
        do {
            try
            {
                System.out.println("Print !");
                System.out.println("1.all");
                System.out.println("2.available (by type)");
                System.out.println("3.occupied (all)");
                System.out.println("4.back");

                int option  = scanner.nextInt();
                switch (option){
                    case 1 -> parkingLot.printAllSlots();
                    case 2 -> {
                        System.out.println("Enter vehicle type(C/B/T):");
                        VehicleType vehicleType = findVehicleType(scanner.nextLine());
                        parkingLot.printAvailableSlots(vehicleType);

                    }
                    case 3 -> parkingLot.printOccupiedSlots();
                    case 4 -> {
                        return;
                    }
                    default -> System.out.println("Not a valid option!");
                }
            }
            catch (Exception e)
            {
                System.out.println(e.getMessage());
            }

        }while (true);

    }

    private void handleUnparking() {

        do {
            try
            {
                System.out.println("Enter ticket id:");
                String ticketId = scanner.nextLine();
                System.out.println("Enter exit time:");
                String exit = scanner.nextLine();
                Ticket ticket = parkingLot.checkoutSlot(ticketId,exit);
                System.out.println("Unpark successfull !");
                System.out.println(ticket);
                return;
            }
            catch (Exception e)
            {
                System.out.println(e.getMessage());
            }

        }while (true);
    }

    private void handleParking() {
        do {
            try {
                System.out.print("Enter the vehicle id :");
                String id = scanner.nextLine();
                System.out.println();
                System.out.println("B -> BIKE");
                System.out.println("C -> CAR");
                System.out.println("T -> TRUCK");
                System.out.print("Enter vehicle type :");
                String type = scanner.nextLine();
                VehicleType vehicleType = findVehicleType(type);
                System.out.println("Enter the color :");
                String color = scanner.nextLine();
                System.out.println("Enter the entry time:");
                String entry = scanner.nextLine();
                String ticketId = parkingLot.bookSlot(id, vehicleType, color, entry);
                System.out.println("Ticket created!  Id -> " + ticketId);
                return;
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }while (true);
    }

    private void initializeParkingLot() {

        System.out.println("Initializing parking lot!");
        System.out.print("Enter floors count: ");
        int floorCount = scanner.nextInt();
        System.out.println();
        Map<VehicleType, Double> perHourCharge = new HashMap<>();
        perHourCharge.put(VehicleType.BIKE, 10.0);
        perHourCharge.put(VehicleType.CAR, 20.0);
        perHourCharge.put(VehicleType.TRUCK, 50.0);

        parkingLot = new ParkingLot(floorCount, new NormalFareCalculator(perHourCharge));
        System.out.println("Add floors and slots !");
        int i = 1;
        while (i <= floorCount) {
            System.out.println("Enter slots vehicle type (seperated by space) for Floor " + i + " :");
            System.out.println("B -> BIKE");
            System.out.println("C -> CAR");
            System.out.println("T -> TRUCK");
            System.out.println("Note : Press q to enter next floor");
            List<VehicleType> vehicleTypes = new ArrayList<>();
            do {
                try {
                    String type = scanner.next();
                    if (type.equalsIgnoreCase("q")) break;
                    VehicleType vehicleType = findVehicleType(type);
                    vehicleTypes.add(vehicleType);

                } catch (Exception e) {
                    System.out.println("Wrong input! try again!");
                    System.out.println("slots created : " + vehicleTypes.size());
                }
            } while (true);
            String floorName = "Floor-" + i;
            parkingLot.addFloor(floorName,vehicleTypes.toArray(new VehicleType[0]) );
            i++;
        }


    }

    private VehicleType findVehicleType(String type) {

        return switch (type.toUpperCase()) {
            case "B" -> VehicleType.BIKE;
            case "C" -> VehicleType.CAR;
            case "T" -> VehicleType.TRUCK;
            default -> throw new RuntimeException("No vehicle type found!");
        };
    }
}
