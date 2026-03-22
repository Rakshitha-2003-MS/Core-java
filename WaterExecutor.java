class WaterExecutor {

    public static void main(String[] water) {
        HomeTank tank = new HomeTank();
        tank.fillWater(1000);
        tank.useWater(250);
        System.out.println(tank.getWaterLevel());
    }
}