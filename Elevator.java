class Elevator {

    static String brand;
    static int capacityPersons;
    static int currentFloor;
    static int totalFloors;
    static boolean isWorking;
    static String type;
    static String location;

    public static boolean createElevator(String br, int capacity, int currFloor, int totFloors, boolean working, String typ, String loc) {

        boolean isElevatorCreated = false;

        boolean isBrandValid = false;
        boolean isCapacityValid = false;
        boolean isCurrentFloorValid = false;
        boolean isTotalFloorsValid = false;
        boolean isWorkingValid = false;
        boolean isTypeValid = false;
        boolean isLocationValid = false;

        if (br != null && !br.isEmpty()) {
            brand = br;
            isBrandValid = true;
        } else {
            System.out.println("Brand not valid");
        }

        if (capacity > 0) {
            capacityPersons = capacity;
            isCapacityValid = true;
        } else {
            System.out.println("Capacity not valid");
        }

        if (currFloor >= 0) {
            currentFloor = currFloor;
            isCurrentFloorValid = true;
        } else {
            System.out.println("Current floor not valid");
        }

        if (totFloors > 0) {
            totalFloors = totFloors;
            isTotalFloorsValid = true;
        } else {
            System.out.println("Total floors not valid");
        }

        isWorking = working;
        isWorkingValid = true;

        if (typ != null && !typ.isEmpty()) {
            type = typ;
            isTypeValid = true;
        } else {
            System.out.println("Type not valid");
        }

        if (loc != null && !loc.isEmpty()) {
            location = loc;
            isLocationValid = true;
        } else {
            System.out.println("Location not valid");
        }

        if (isBrandValid == true && isCapacityValid == true &&
            isCurrentFloorValid == true && isTotalFloorsValid == true &&
            isWorkingValid == true && isTypeValid == true &&
            isLocationValid == true)

            isElevatorCreated = true;

        return isElevatorCreated;
    }

    public static void getElevatorDetails() {
        System.out.println("Fetching Elevator Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Capacity (Persons) : " + capacityPersons);
        System.out.println("Current Floor : " + currentFloor);
        System.out.println("Total Floors : " + totalFloors);
        System.out.println("Working Status : " + isWorking);
        System.out.println("Type : " + type);
        System.out.println("Location : " + location);
    }
}