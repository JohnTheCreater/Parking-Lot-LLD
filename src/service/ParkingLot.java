package service;

import manager.ticket.TicketManager;
import manager.vehicle.VehicleManager;
import model.parking_lot.Floor;
import model.parking_lot.Slot;
import model.parking_lot.Ticket;
import model.vehicle.Vehicle;
import model.vehicle.VehicleType;
import service.fare.FareCalculator;


public class ParkingLot {

    private final Floor[] floors;
    private int floorPointer = 0;
    private final TicketManager ticketManager = new TicketManager();
    private final VehicleManager vehicleManager = new VehicleManager();
    private final FareCalculator fareCalculator;

    public ParkingLot(int floorCount, FareCalculator fareCalculator)
    {
        floors = new Floor[floorCount];
        this.fareCalculator = fareCalculator;
    }

    public void addFloor(String floorId,VehicleType[] slotTypes)
    {
        if(floorPointer >= floors.length) throw new RuntimeException("model.parking_lot.Floor cannot be added!");
        Floor floor = new Floor(floorId,slotTypes);
        floors[floorPointer++] = floor;
    }

    public String bookSlot(String id, VehicleType vehicleType, String color,String entry)
    {
        Vehicle vehicle = vehicleManager.createVehicle(id,vehicleType,color);
        Slot availableSlot = getAvailableSlot(vehicle.getVehicleType());
        availableSlot.book(vehicle);
        return ticketManager.createTicket(vehicle,entry,availableSlot);
    }

    public Ticket checkoutSlot(String ticketId,String exit)
    {
        Ticket ticket = ticketManager.getTicket(ticketId);
        if(ticket == null) throw new RuntimeException("No Ticket Found!");
        Slot slot = ticket.getSlot();

        double price = fareCalculator.calculate(ticket.getEntry(),exit,ticket.getSlot().getVehicleType());
        ticketManager.closeTicket(ticketId,exit,price);
        vehicleManager.removeVehicle(ticket.getSlot().getCurrentVehicle().getId());
        slot.checkout();
        return ticket;
    }

    private Slot getAvailableSlot(VehicleType vehicleType) {

        for(Floor floor : floors)
        {
            for(Slot slot : floor.getSlots())
            {
                if(slot.getVehicleType() == vehicleType && slot.isAvailable())
                    return slot;
            }
        }
        throw new RuntimeException("No Slots Available!");
    }

    public void printAllSlots()
    {
        System.out.println("All slots info!");
        for(Floor floor : floors)
        {
            for(Slot slot : floor.getSlots())
            {
                System.out.print(slot.getId() + "-"+slot.getVehicleType()+"-"+slot.isAvailable() +" ");
            }
            System.out.println();
        }
    }

    public void printAvailableSlots(VehicleType vehicleType)
    {
        System.out.println("All slots info!");
        for(Floor floor : floors)
        {
            for(Slot slot : floor.getSlots())
            {
                if(slot.getVehicleType() == vehicleType && slot.isAvailable())
                    System.out.print(slot.getId() + "-"+slot.getVehicleType()+"-"+slot.isAvailable() +" ");
            }
            System.out.println();
        }
    }

    public void printOccupiedSlots()
    {
        System.out.println("All slots info!");
        for(Floor floor : floors)
        {
            for(Slot slot : floor.getSlots())
            {
                if(!slot.isAvailable())
                    System.out.print(slot.getId() + "-"+slot.getCurrentVehicle().getId()+" ");
            }
            System.out.println();
        }
    }

    public void searchAndPrint(String vehicleId)
    {
        for(Floor floor : floors)
        {
            for(Slot slot : floor.getSlots())
            {
                Vehicle vehicle = slot.getCurrentVehicle();
               if(vehicle != null && vehicle.getId().equals(vehicleId))
               {
                   System.out.println("Vehicle "+"VehicleNumber "+"= "+vehicleId +" Found!");
                   System.out.println("Vehicle type : "+vehicle.getVehicleType());
                   System.out.println("Floor :" +floor.getId());
                   System.out.println("Slot :"+slot.getId());
                   Ticket ticket = ticketManager.getTicketByVehicleId(vehicleId);
                   if(ticket == null) throw new RuntimeException("No ticket found for a slot vehicle!");
                   System.out.println(ticket);
                   return;
               }
            }
            System.out.println("No vehicle found!");
        }
    }



}
