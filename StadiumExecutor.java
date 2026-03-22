class StadiumExecutor {

    public static void main(String[] stadiumData) {
        CricketStadium stadium = new CricketStadium();
        stadium.allowEntry(50000);
        stadium.allowExit(12000);
        System.out.println(stadium.getAudienceCount());
    }
}