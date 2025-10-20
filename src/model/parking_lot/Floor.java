package model.parking_lot;

import model.vehicle.VehicleType;

public class Floor {

    private final String id;
    private final Slot[] slots;
    private final int slotCount;


    public Floor(String id,VehicleType[] slotTypes)
    {
        this.id = id;
        this.slotCount = slotTypes.length;
        slots = new Slot[slotCount];
        initializeSlots(slotTypes);
    }

    private void initializeSlots(VehicleType[] slotTypes) {

        int i = 1;
        for(VehicleType vehicleType : slotTypes)
        {
            String slotId = this.id +"-"+i;
            Slot slot = new Slot(slotId,vehicleType);
            slots[i-1] = slot;
            i++;
        }
    }

    public String getId()
    {
        return this.id;
    }

    public Slot[] getSlots()
    {
        return this.slots;
    }

    public int getSlotCount()
    {
        return this.slotCount;
    }



}
