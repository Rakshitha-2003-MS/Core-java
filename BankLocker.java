class BankLocker {

    int usedLockers;

    public int getUsedLockers() {
        return usedLockers;
    }

    public void allocateLockers(int lockersAllocated) {
        usedLockers = usedLockers + lockersAllocated;
    }

    public void releaseLockers(int lockersReleased) {
        usedLockers = usedLockers - lockersReleased;
    }
}