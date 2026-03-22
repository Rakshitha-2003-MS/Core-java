class Flight {

    int availableSeats;

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void bookSeats(int seatsBooked) {
        availableSeats = availableSeats - seatsBooked;
    }

    public void cancelSeats(int seatsCancelled) {
        availableSeats = availableSeats + seatsCancelled;
    }
}

