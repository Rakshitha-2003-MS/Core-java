class CricBuzExecutor {
    public static void main(String[] args) {
        CricBuz cric = new CricBuz();

        cric.addTeamName("India");
        cric.addTeamName("Australia");
        cric.addTeamName("England");
        cric.addTeamName("New Zealand");
        cric.addTeamName("South Africa");
        cric.addTeamName("Pakistan");
        cric.addTeamName("West Indies");
        cric.addTeamName("Sri Lanka");

        cric.getTeamNames();
    }
}
