package manager.ticket;

import model.parking_lot.Slot;
import model.parking_lot.Ticket;
import model.vehicle.Vehicle;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class TicketManager {

    private final Map<String,Ticket> tickets = new HashMap<>();
    private final Random random = new Random();

    public String createTicket(Vehicle vehicle, String entry, Slot slot)
    {
        String ticketId ="";
        do {
            ticketId = (random.nextInt(9000) + 1000) + "" ;

        }while (tickets.containsKey(ticketId));

        Ticket ticket = new Ticket(ticketId,vehicle,entry,slot);
        addTicket(ticket);
        return ticketId;

    }

    private void addTicket(Ticket ticket)
    {
        this.tickets.put(ticket.getId(),ticket);
    }

    public void closeTicket(String ticketId,String exit,double price)
    {

        Ticket ticket = tickets.get(ticketId);
        ticket.closeTicket(exit,price);
    }

    public Ticket getTicket(String ticketId)
    {
        return tickets.get(ticketId);
    }

    public Ticket getTicketByVehicleId(String vehicleId)
    {
        for(Ticket ticket: tickets.values())
        {
            if(ticket.isActive() && ticket.getSlot().getCurrentVehicle().getId().equals(vehicleId))
                return ticket;
        }
        return null;
    }
}
