class VehicleExecutor {

    public static void main(String[] drive) {
        electricScooter scooty = new electricScooter();
        scooty.decreaseSpeed(10);
        System.out.println(scooty.getSpeed());
    }
}