class GPSExecutor {

    public static void main(String[] gpsData) {
        NavigationSystem gps = new NavigationSystem();
        System.out.println(gps.findLocation());
    }
}