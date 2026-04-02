class RestaurantExecutor{

	public static void main(String[] eat){
	
		Restaurant restuarant = new Restaurant();
		
		restuarant.addFoodName("Masala Dosa");
		restuarant.addFoodName("Rava Idli");
		restuarant.addFoodName("Roti");
		restuarant.addFoodName("Mushroom fried rice");
		restuarant.addFoodName("Vada");
		
		restuarant.getFoods();
	}
}