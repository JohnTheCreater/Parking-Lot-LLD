package model.parking_lot;

import model.vehicle.Vehicle;

public class Ticket {

    private final String id;
    private final Vehicle vehicle;
    private final String entry;
    private final Slot slot;

    private double price;
    private String exit;
    private boolean isActive;

    public Ticket(String id, Vehicle vehicle, String entry,Slot slot)
    {
        this.id = id;
        this.vehicle = vehicle;
        this.entry = entry;
        this.isActive = true;
        this.slot = slot;
    }


    public void closeTicket(String exit,double price)
    {
        this.exit = exit;
        this.price = price;
        this.isActive = false;
    }

    public String getId()
    {
        return this.id;
    }
    public String getEntry()
    {
        return this.entry;
    }
    public String getExit()
    {
        return this.exit;
    }

    public double getPrice()
    {
        return this.price;
    }

    public boolean isActive() {
        return isActive;
    }

    public  String toString()
    {
        StringBuilder str = new StringBuilder();
        str.append("Ticket - ").append(this.id).append("\n");
        str.append("Vehicle Id - ").append(this.vehicle.getId());
        str.append("\n");
        str.append("Entry - ").append(this.entry);
        str.append("\n");
        str.append("Slot - ").append(this.slot.getId());
        str.append("\n");
        str.append("Exit - ").append(this.exit == null ? "--" : this.exit);
        str.append("\n");
        str.append("Price - ").append(this.price == 0 ? "--" : this.price);
        str.append("\n");
        str.append("status - ").append(this.isActive);
        str.append("\n");
        return str.toString();
    }

    public Slot getSlot() {
        return slot;
    }
}
