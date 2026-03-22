class Battery {

    int chargeLevel;

    public int getChargeLevel() {
        return chargeLevel;
    }

    public void chargeBattery(int chargeAdded) {
        chargeLevel = chargeLevel + chargeAdded;
    }

    public void consumeCharge(int chargeUsed) {
        chargeLevel = chargeLevel - chargeUsed;
    }
}