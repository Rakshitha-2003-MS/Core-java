class WaterTank {

    int waterLevel;

    public int getWaterLevel() {
        return waterLevel;
    }

    public void fillWater(int litersAdded) {
        waterLevel = waterLevel + litersAdded;
    }

    public void useWater(int litersUsed) {
        waterLevel = waterLevel - litersUsed;
    }
}