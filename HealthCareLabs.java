class HealthCareLabs {

    static String medicineName;
    static String manufacturer;
    static double price;
    static String dosage;
    static String expiryDate;
    static String composition;
    static boolean isPrescriptionRequired;
    static int stockQuantity;

    public static boolean createMedicine(String medName, String manu, double pr, String dose, String expDate, String comp, boolean prescription,
                                         int stock) {

        boolean isMedicineCreated = false;
        boolean isMedicineNameValid = false;
        boolean isManufacturerValid = false;
        boolean isPriceValid = false;
        boolean isDosageValid = false;
        boolean isExpiryValid = false;
        boolean isCompositionValid = false;
        boolean isPrescriptionValid = false;
        boolean isStockValid = false;

        if (medName != null && !medName.isEmpty()) {
            medicineName = medName;
            isMedicineNameValid = true;
        } else {
            System.out.println("Medicine name not valid");
        }

        if (manu != null && !manu.isEmpty()) {
            manufacturer = manu;
            isManufacturerValid = true;
        } else {
            System.out.println("Manufacturer not valid");
        }

        if (pr > 0) {
            price = pr;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (dose != null && !dose.isEmpty()) {
            dosage = dose;
            isDosageValid = true;
        } else {
            System.out.println("Dosage not valid");
        }

        if (expDate != null && !expDate.isEmpty()) {
            expiryDate = expDate;
            isExpiryValid = true;
        } else {
            System.out.println("Expiry date not valid");
        }

        if (comp != null && !comp.isEmpty()) {
            composition = comp;
            isCompositionValid = true;
        } else {
            System.out.println("Composition not valid");
        }

        isPrescriptionRequired = prescription;
        isPrescriptionValid = true;

        if (stock >= 0) {
            stockQuantity = stock;
            isStockValid = true;
        } else {
            System.out.println("Stock quantity not valid");
        }

        if (isMedicineNameValid == true && isManufacturerValid == true &&
            isPriceValid == true && isDosageValid == true &&
            isExpiryValid == true && isCompositionValid == true &&
            isPrescriptionValid == true && isStockValid == true)

            isMedicineCreated = true;

        return isMedicineCreated;
    }

    public static void getMedicine() {
        System.out.println("Fetching Medicine Details...........");
        System.out.println("Medicine Name : " + medicineName);
        System.out.println("Manufacturer : " + manufacturer);
        System.out.println("Price : " + price);
        System.out.println("Dosage : " + dosage);
        System.out.println("Expiry Date : " + expiryDate);
        System.out.println("Composition : " + composition);
        System.out.println("Prescription Required : " + isPrescriptionRequired);
        System.out.println("Stock Quantity : " + stockQuantity);
    }
}