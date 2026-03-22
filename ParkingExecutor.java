class ParkingExecutor {

    public static void main(String[] parkingData) {
        MallParking parking = new MallParking();
        parking.parkVehicles(120);
        parking.removeVehicles(35);
        System.out.println(parking.getOccupiedSlots());
    }
}