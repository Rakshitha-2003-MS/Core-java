class Hotel {

    int bookedRooms;

    public int getBookedRooms() {
        return bookedRooms;
    }

    public void checkInGuests(int roomsBooked) {
        bookedRooms = bookedRooms + roomsBooked;
    }

    public void checkOutGuests(int roomsFreed) {
        bookedRooms = bookedRooms - roomsFreed;
    }
}