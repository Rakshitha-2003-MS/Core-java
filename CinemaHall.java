class CinemaHall {

    int bookedTickets;

    public int getBookedTickets() {
        return bookedTickets;
    }

    public void bookTickets(int ticketsBooked) {
        bookedTickets = bookedTickets + ticketsBooked;
    }

    public void cancelTickets(int ticketsCancelled) {
        bookedTickets = bookedTickets - ticketsCancelled;
    }
}