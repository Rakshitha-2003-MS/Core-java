class FoodPandaExecutor {
    public static void main(String[] args) {

        String foodName;
        double price;
        int quantity;

        foodName = "Chicken Dum Biryani";
        quantity = 2;
        price = FoodPanda.search(foodName);
        System.out.println("Ordered " + quantity + " plates of " + foodName + " and the price per plate is " + price);

        foodName = "Mutton Biryani";
        quantity = 1;
        price = FoodPanda.search(foodName);
        System.out.println("Ordered " + quantity + " plates of " + foodName + " and the price per plate is " + price);

        foodName = "Veg Biryani";
        quantity = 3;
        price = FoodPanda.search(foodName);
        System.out.println("Ordered " + quantity + " plates of " + foodName + " and the price per plate is " + price);

        foodName = "Paneer Biryani";
        quantity = 1;
        price = FoodPanda.search(foodName);
        System.out.println("Ordered " + quantity + " plates of " + foodName + " and the price per plate is " + price);

        foodName = "Egg Biryani";
        quantity = 2;
        price = FoodPanda.search(foodName);
        System.out.println("Ordered " + quantity + " plates of " + foodName + " and the price per plate is " + price);

        foodName = "Butter Chicken";
        quantity = 1;
        price = FoodPanda.search(foodName);
        System.out.println("Ordered " + quantity + " plates of " + foodName + " and the price per plate is " + price);

        foodName = "Paneer Butter Masala";
        quantity = 2;
        price = FoodPanda.search(foodName);
        System.out.println("Ordered " + quantity + " plates of " + foodName + " and the price per plate is " + price);

        foodName = "Kadai Chicken";
        quantity = 1;
        price = FoodPanda.search(foodName);
        System.out.println("Ordered " + quantity + " plates of " + foodName + " and the price per plate is " + price);

        foodName = "Kadai Paneer";
        quantity = 2;
        price = FoodPanda.search(foodName);
        System.out.println("Ordered " + quantity + " plates of " + foodName + " and the price per plate is " + price);

        foodName = "Dal Tadka";
        quantity = 1;
        price = FoodPanda.search(foodName);
        System.out.println("Ordered " + quantity + " plates of " + foodName + " and the price per plate is " + price);

        System.out.println("\n----- Order Placed Successfully -----");
    }
}