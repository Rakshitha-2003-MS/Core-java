class CinemaExecutor {

    public static void main(String[] cinemas) {
        Multiplex cinema = new Multiplex();
        cinema.bookTickets(200);
        cinema.cancelTickets(45);
        System.out.println(cinema.getBookedTickets());
    }
}