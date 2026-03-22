class BatteryExecutor {

    public static void main(String[] charge) {
        MobileBattery battery = new MobileBattery();
        battery.chargeBattery(80);
        battery.consumeCharge(30);
        System.out.println(battery.getChargeLevel());
    }
}