class HotelExecutor {

    public static void main(String[] hotelData) {
        LuxuryHotel hotel = new LuxuryHotel();
        hotel.checkInGuests(80);
        hotel.checkOutGuests(20);
        System.out.println(hotel.getBookedRooms());
    }
}