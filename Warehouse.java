class Warehouse {

    int storedPackages;

    public int getStoredPackages() {
        return storedPackages;
    }

    public void receivePackages(int packagesReceived) {
        storedPackages = storedPackages + packagesReceived;
    }

    public void dispatchPackages(int packagesSent) {
        storedPackages = storedPackages - packagesSent;
    }
}