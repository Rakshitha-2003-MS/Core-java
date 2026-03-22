class RestaurantExecutor {

    public static void main(String[] restaurantData) {
        FineDiningRestaurant restaurant = new FineDiningRestaurant();
        restaurant.assignTables(12);
        restaurant.freeTables(4);
        System.out.println(restaurant.getOccupiedTables());
    }
}