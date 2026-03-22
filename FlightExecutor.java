class FlightExecutor {

    public static void main(String[] flightDetails) {
        DomesticFlight flight = new DomesticFlight();
        flight.cancelSeats(50);
        flight.bookSeats(30);
        System.out.println(flight.getAvailableSeats());
    }
}