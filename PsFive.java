class PsFive {

    static String brand;
    static String model;
    static double price;
    static int storageGB;
    static boolean isDigitalEdition;
    static String color;
    static int numberOfControllers;
    static boolean is4KSupported;
    static String processor;
    static int warrantyYears;

    public static boolean createPsFive(String br, String mod, double pr, int storage, boolean digitalEd, String col, int controllers, 
										boolean support4K, String proc, int warrantyYr) {

        boolean isPsFiveCreated = false;
        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isPriceValid = false;
        boolean isStorageValid = false;
        boolean isDigitalValid = false;
        boolean isColorValid = false;
        boolean isControllerValid = false;
        boolean is4KValid = false;
        boolean isProcessorValid = false;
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

        if (storage > 0) {
            storageGB = storage;
            isStorageValid = true;
        } else {
            System.out.println("Storage not valid");
        }

        isDigitalEdition = digitalEd;
        isDigitalValid = true;

        if (col != null && !col.isEmpty()) {
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        if (controllers > 0) {
            numberOfControllers = controllers;
            isControllerValid = true;
        } else {
            System.out.println("Controllers not valid");
        }

        is4KSupported = support4K;
        is4KValid = true;

        if (proc != null && !proc.isEmpty()) {
            processor = proc;
            isProcessorValid = true;
        } else {
            System.out.println("Processor not valid");
        }

        if (warrantyYr > 0) {
            warrantyYears = warrantyYr;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty not valid");
        }

        if (isBrandValid == true && isModelValid == true && isPriceValid == true &&
            isStorageValid == true && isDigitalValid == true && isColorValid == true &&
            isControllerValid == true && is4KValid == true &&
            isProcessorValid == true && isWarrantyValid == true)

            isPsFiveCreated = true;

        return isPsFiveCreated;
    }

    public static void getPsFiveDetails() {
        System.out.println("Fetching PS5 Details...........");
        System.out.println("Brand is : " + brand);
        System.out.println("Model is : " + model);
        System.out.println("Price is : " + price);
        System.out.println("Storage (GB) : " + storageGB);
        System.out.println("Digital Edition : " + isDigitalEdition);
        System.out.println("Color is : " + color);
        System.out.println("Number of Controllers : " + numberOfControllers);
        System.out.println("4K Supported : " + is4KSupported);
        System.out.println("Processor : " + processor);
        System.out.println("Warranty Years : " + warrantyYears);
    }
}