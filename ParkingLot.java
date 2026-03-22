class ParkingLot {

    int occupiedSlots;

    public int getOccupiedSlots() {
        return occupiedSlots;
    }

    public void parkVehicles(int vehiclesParked) {
        occupiedSlots = occupiedSlots + vehiclesParked;
    }

    public void removeVehicles(int vehiclesRemoved) {
        occupiedSlots = occupiedSlots - vehiclesRemoved;
    }
}