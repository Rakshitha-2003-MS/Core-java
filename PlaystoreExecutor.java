class PlaystoreExecutor {
    public static void main(String[] args) {

        boolean createApp = Playstore.createApp("WhatsApp", "Meta", 85.5, 4.3, 500000000, true, "Communication", "2.24.1", "15-02-2026");

        Playstore.getAppDetails();
    }
}