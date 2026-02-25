class Girias {

    static String brand;
    static String model;
    static double price;
    static int capacityKg;
    static String type;
    static int warrantyYears;
    static boolean isInverterTechnology;
    static String color;
    static int spinSpeedRPM;
    static String energyRating;

    public static boolean createWashingMachine(String br, String mod, double pr, int cap, String typ, int warranty,  boolean inverter, String col,
                                               int spin, String rating) {

        boolean isWashingMachineCreated = false;
        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isCapacityValid = false;
        boolean isTypeValid = false;
        boolean isWarrantyValid = false;
        boolean isInverterValid = false;
        boolean isColorValid = false;
        boolean isSpinValid = false;
        boolean isRatingValid = false;

        if (br != null && !br.isEmpty()) {
            brand = br;
            isBrandValid = true;
        } else {
            System.out.println("Brand not valid");
        }

        if (mod != null && !mod.isEmpty()) {
            model = mod;
            isModelValid = true;
        } else {
            System.out.println("Model not valid");
        }

        if (pr > 0) {
            price = pr;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (cap > 0) {
            capacityKg = cap;
            isCapacityValid = true;
        } else {
            System.out.println("Capacity not valid");
        }

        if (typ != null && !typ.isEmpty()) {
            type = typ;
            isTypeValid = true;
        } else {
            System.out.println("Type not valid");
        }

        if (warranty > 0) {
            warrantyYears = warranty;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty not valid");
        }

        isInverterTechnology = inverter;
        isInverterValid = true;

        if (col != null && !col.isEmpty()) {
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        if (spin > 0) {
            spinSpeedRPM = spin;
            isSpinValid = true;
        } else {
            System.out.println("Spin speed not valid");
        }

        if (rating != null && !rating.isEmpty()) {
            energyRating = rating;
            isRatingValid = true;
        } else {
            System.out.println("Energy rating not valid");
        }

        if (isBrandValid == true && isModelValid == true && isPriceValid == true &&
            isCapacityValid == true && isTypeValid == true && isWarrantyValid == true &&
            isInverterValid == true && isColorValid == true &&
            isSpinValid == true && isRatingValid == true)

            isWashingMachineCreated = true;

        return isWashingMachineCreated;
    }

    public static void getWashingMachineDetails() {
        System.out.println("Fetching Washing Machine Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Price : " + price);
        System.out.println("Capacity (Kg) : " + capacityKg);
        System.out.println("Type : " + type);
        System.out.println("Warranty Years : " + warrantyYears);
        System.out.println("Inverter Technology : " + isInverterTechnology);
        System.out.println("Color : " + color);
        System.out.println("Spin Speed (RPM) : " + spinSpeedRPM);
        System.out.println("Energy Rating : " + energyRating);
    }
}