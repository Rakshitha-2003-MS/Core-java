class Bus {

    int passengerCount;

    public int getPassengerCount() {
        return passengerCount;
    }

    public void boardPassengers(int passengersBoarded) {
        passengerCount = passengerCount + passengersBoarded;
    }

    public void dropPassengers(int passengersDropped) {
        passengerCount = passengerCount - passengersDropped;
    }
}