class Lg {

    static String brand;
    static String model;
    static double price;
    static int capacityLitres;
    static String type;
    static boolean isDoubleDoor;
    static String energyRating;
    static String color;
    static boolean hasInverterCompressor;
    static int warrantyYears;

    public static boolean createRefrigerator(String br, String mod, double pr, int cap, String typ, boolean doubleDoor, String rating, String col,
                                             boolean inverter, int warranty) {

        boolean isRefrigeratorCreated = false;
        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isCapacityValid = false;
        boolean isTypeValid = false;
        boolean isDoubleDoorValid = false;
        boolean isRatingValid = false;
        boolean isColorValid = false;
        boolean isInverterValid = false;
        boolean isWarrantyValid = false;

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
            capacityLitres = cap;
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

        isDoubleDoor = doubleDoor;
        isDoubleDoorValid = true;

        if (rating != null && !rating.isEmpty()) {
            energyRating = rating;
            isRatingValid = true;
        } else {
            System.out.println("Energy rating not valid");
        }

        if (col != null && !col.isEmpty()) {
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        hasInverterCompressor = inverter;
        isInverterValid = true;

        if (warranty > 0) {
            warrantyYears = warranty;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty not valid");
        }

        if (isBrandValid == true && isModelValid == true &&
            isPriceValid == true && isCapacityValid == true &&
            isTypeValid == true && isDoubleDoorValid == true &&
            isRatingValid == true && isColorValid == true &&
            isInverterValid == true && isWarrantyValid == true)

            isRefrigeratorCreated = true;

        return isRefrigeratorCreated;
    }

    public static void getRefrigeratorDetails() {
        System.out.println("Fetching Refrigerator Details...........");
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Price : " + price);
        System.out.println("Capacity (Litres) : " + capacityLitres);
        System.out.println("Type : " + type);
        System.out.println("Double Door : " + isDoubleDoor);
        System.out.println("Energy Rating : " + energyRating);
        System.out.println("Color : " + color);
        System.out.println("Inverter Compressor : " + hasInverterCompressor);
        System.out.println("Warranty Years : " + warrantyYears);
    }
}