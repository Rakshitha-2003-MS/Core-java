class BusExecutor {

    public static void main(String[] busData) {
        CityBus bus = new CityBus();
        bus.boardPassengers(45);
        bus.dropPassengers(12);
        System.out.println(bus.getPassengerCount());
    }
}