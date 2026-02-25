class Camera {

    static String brand;
    static String model;
    static double price;
    static int megapixel;
    static String lensType;
    static boolean isWifiSupported;
    static boolean isBluetoothSupported;
    static String color;
    static int warrantyYears;
    static String sensorType;

    public static boolean createCamera(String brnd, String mod, double pr, int mp, String lensTyp, boolean wifiSup, boolean btSup,  String col,
                                	int warrantyYr, String sensorTyp) {

        boolean isCameraCreated = false;
        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isMegapixelValid = false;
        boolean isLensValid = false;
        boolean isWifiValid = false;
        boolean isBluetoothValid = false;
        boolean isColorValid = false;
        boolean isWarrantyValid = false;
        boolean isSensorValid = false;

        if (brnd != null && !brnd.isEmpty()) {
            brand = brnd;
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

        if (mp > 0) {
            megapixel = mp;
            isMegapixelValid = true;
        } else {
            System.out.println("Megapixel not valid");
        }

        if (lensTyp != null && !lensTyp.isEmpty()) {
            lensType = lensTyp;
            isLensValid = true;
        } else {
            System.out.println("Lens type not valid");
        }

        isWifiSupported = wifiSup;
        isWifiValid = true;

        isBluetoothSupported = btSup;
        isBluetoothValid = true;

        if (col != null && !col.isEmpty()) {
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        if (warrantyYr > 0) {
            warrantyYears = warrantyYr;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty not valid");
        }

        if (sensorTyp != null && !sensorTyp.isEmpty()) {
            sensorType = sensorTyp;
            isSensorValid = true;
        } else {
            System.out.println("Sensor type not valid");
        }

        if (isBrandValid == true && isModelValid == true && isPriceValid == true &&
            isMegapixelValid == true && isLensValid == true && isWifiValid == true &&
            isBluetoothValid == true && isColorValid == true &&
            isWarrantyValid == true && isSensorValid == true)

            isCameraCreated = true;

        return isCameraCreated;
    }

    public static void getCameraDetails() {
        System.out.println("Fetching Camera Details...........");
        System.out.println("Brand is : " + brand);
        System.out.println("Model is : " + model);
        System.out.println("Price is : " + price);
        System.out.println("Megapixel is : " + megapixel);
        System.out.println("Lens Type is : " + lensType);
        System.out.println("WiFi Supported : " + isWifiSupported);
        System.out.println("Bluetooth Supported : " + isBluetoothSupported);
        System.out.println("Color is : " + color);
        System.out.println("Warranty Years : " + warrantyYears);
        System.out.println("Sensor Type : " + sensorType);
    }
}