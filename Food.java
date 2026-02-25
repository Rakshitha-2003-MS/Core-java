class Food {

    static String foodName;
    static double price;
    static String type;
    static int calories;
    static boolean isVeg;

    public static boolean createFood(String fName, double pr, String typ, int cal, boolean veg) {

        boolean isFoodCreated = false;
        boolean isFoodNameValid = false;
        boolean isPriceValid = false;
        boolean isTypeValid = false;
        boolean isCaloriesValid = false;
        boolean isVegValid = false;

        if (fName != null && !fName.isEmpty()) {
            foodName = fName;
            isFoodNameValid = true;
        } else {
            System.out.println("Food name not valid");
        }

        if (pr > 0) {
            price = pr;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (typ != null && !typ.isEmpty()) {
            type = typ;
            isTypeValid = true;
        } else {
            System.out.println("Type not valid");
        }

        if (cal > 0) {
            calories = cal;
            isCaloriesValid = true;
        } else {
            System.out.println("Calories not valid");
        }

        isVeg = veg;
        isVegValid = true;

        if (isFoodNameValid == true && isPriceValid == true &&
            isTypeValid == true && isCaloriesValid == true &&
            isVegValid == true)

            isFoodCreated = true;

        return isFoodCreated;
    }

    public static void getFoodDetails() {
        System.out.println("Fetching Food Details...........");
        System.out.println("Food Name : " + foodName);
        System.out.println("Price : " + price);
        System.out.println("Type : " + type);
        System.out.println("Calories : " + calories);
        System.out.println("Is Veg : " + isVeg);
    }
}