class LockerExecutor {

    public static void main(String[] lockerData) {
        PremiumLocker locker = new PremiumLocker();
        locker.allocateLockers(40);
        locker.releaseLockers(10);
        System.out.println(locker.getUsedLockers());
    }
}