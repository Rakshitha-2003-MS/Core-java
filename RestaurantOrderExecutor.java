class RestaurantOrderExecutor {

    public static void main(String[] orderData) {
        OnlineRestaurant restaurant = new OnlineRestaurant();
        System.out.println(restaurant.processOrders());
    }
}