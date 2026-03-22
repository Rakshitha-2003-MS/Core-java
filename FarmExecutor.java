class FarmExecutor {

    public static void main(String[] farmData) {
        DairyFarm farm = new DairyFarm();
        farm.addAnimals(60);
        farm.sellAnimals(15);
        System.out.println(farm.getTotalAnimals());
    }
}