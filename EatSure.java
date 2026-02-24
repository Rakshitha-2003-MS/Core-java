class EatSure {
	public static double search(String foodName) {

		double price = 0.0;

		if (foodName == "Classic Veg Burger") {
			price = 129.00;
			return price;
		}
		else if (foodName == "Crispy Chicken Burger") {
			price = 169.00;
			return price;
		}
		else if (foodName == "Paneer Zinger Burger") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Chicken Zinger Burger") {
			price = 219.00;
			return price;
		}
		else if (foodName == "Veg Loaded Wrap") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Chicken Loaded Wrap") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Veg Rice Combo") {
			price = 159.00;
			return price;
		}
		else if (foodName == "Chicken Rice Combo") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Paneer Rice Combo") {
			price = 179.00;
			return price;
		}
		else if (foodName == "Veg Gravy Meal") {
			price = 169.00;
			return price;
		}
		else if (foodName == "Chicken Gravy Meal") {
			price = 219.00;
			return price;
		}
		else if (foodName == "Paneer Gravy Meal") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Veg Delight Combo") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Chicken Delight Combo") {
			price = 229.00;
			return price;
		}
		else if (foodName == "Veg Supreme Combo") {
			price = 179.00;
			return price;
		}
		else if (foodName == "Chicken Supreme Combo") {
			price = 249.00;
			return price;
		}
		else if (foodName == "Paneer Tikka Roll") {
			price = 159.00;
			return price;
		}
		else if (foodName == "Chicken Tikka Roll") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Veg Cheese Roll") {
			price = 139.00;
			return price;
		}
		else if (foodName == "Chicken Cheese Roll") {
			price = 179.00;
			return price;
		}
		else if (foodName == "Veg Nuggets") {
			price = 119.00;
			return price;
		}
		else if (foodName == "Chicken Nuggets") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Veg Popcorn") {
			price = 109.00;
			return price;
		}
		else if (foodName == "Chicken Popcorn") {
			price = 139.00;
			return price;
		}
		else if (foodName == "Veg Hotdog") {
			price = 129.00;
			return price;
		}
		else if (foodName == "Chicken Hotdog") {
			price = 169.00;
			return price;
		}
		else if (foodName == "Veg Sub Sandwich") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Chicken Sub Sandwich") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Paneer Sub Sandwich") {
			price = 169.00;
			return price;
		}
		else if (foodName == "Veg Mexican Bowl") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Chicken Mexican Bowl") {
			price = 249.00;
			return price;
		}
		else if (foodName == "Veg Pasta Bowl") {
			price = 179.00;
			return price;
		}
		else if (foodName == "Chicken Pasta Bowl") {
			price = 229.00;
			return price;
		}
		else if (foodName == "Veg Salad Bowl") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Chicken Salad Bowl") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Paneer Salad Bowl") {
			price = 179.00;
			return price;
		}
		else if (foodName == "Veg Breakfast Combo") {
			price = 129.00;
			return price;
		}
		else if (foodName == "Egg Breakfast Combo") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Chicken Breakfast Combo") {
			price = 179.00;
			return price;
		}
		else if (foodName == "Veg Club Sandwich") {
			price = 139.00;
			return price;
		}
		else if (foodName == "Chicken Club Sandwich") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Veg Stuffed Paratha") {
			price = 99.00;
			return price;
		}
		else if (foodName == "Paneer Stuffed Paratha") {
			price = 129.00;
			return price;
		}
		else if (foodName == "Chicken Stuffed Paratha") {
			price = 169.00;
			return price;
		}
		else if (foodName == "Veg Combo Feast") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Chicken Combo Feast") {
			price = 269.00;
			return price;
		}
		else if (foodName == "Paneer Combo Feast") {
			price = 229.00;
			return price;
		}
		else if (foodName == "Veg Cheese Melt") {
			price = 159.00;
			return price;
		}
		else if (foodName == "Chicken Cheese Melt") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Veg Party Pack") {
			price = 299.00;
			return price;
		}
		else if (foodName == "Chicken Party Pack") {
			price = 399.00;
			return price;
		}
		else if (foodName == "Paneer Party Pack") {
			price = 349.00;
			return price;
		}
		else if (foodName == "Veg Supreme Feast") {
			price = 279.00;
			return price;
		}
		else if (foodName == "Chicken Supreme Feast") {
			price = 429.00;
			return price;
		}
		else {
			System.out.println("No food found!");
		}
		return price;
	}
	
	public static double search(String foodName, int quantity) {

		double price = 0.0;

		if (foodName == "Classic Veg Burger") {
			price = 129.00 * quantity;
			return price;
		}
		else if (foodName == "Crispy Chicken Burger") {
			price = 169.00 * quantity;
			return price;
		}
		else if (foodName == "Paneer Zinger Burger") {
			price = 189.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Zinger Burger") {
			price = 219.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Loaded Wrap") {
			price = 149.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Loaded Wrap") {
			price = 189.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Rice Combo") {
			price = 159.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Rice Combo") {
			price = 199.00 * quantity;
			return price;
		}
		else if (foodName == "Paneer Rice Combo") {
			price = 179.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Gravy Meal") {
			price = 169.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Gravy Meal") {
			price = 219.00 * quantity;
			return price;
		}
		else if (foodName == "Paneer Gravy Meal") {
			price = 199.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Delight Combo") {
			price = 149.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Delight Combo") {
			price = 229.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Supreme Combo") {
			price = 179.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Supreme Combo") {
			price = 249.00 * quantity;
			return price;
		}
		else if (foodName == "Paneer Tikka Roll") {
			price = 159.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Tikka Roll") {
			price = 189.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Cheese Roll") {
			price = 139.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Cheese Roll") {
			price = 179.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Nuggets") {
			price = 119.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Nuggets") {
			price = 149.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Popcorn") {
			price = 109.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Popcorn") {
			price = 139.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Hotdog") {
			price = 129.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Hotdog") {
			price = 169.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Sub Sandwich") {
			price = 149.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Sub Sandwich") {
			price = 189.00 * quantity;
			return price;
		}
		else if (foodName == "Paneer Sub Sandwich") {
			price = 169.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Mexican Bowl") {
			price = 199.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Mexican Bowl") {
			price = 249.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Pasta Bowl") {
			price = 179.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Pasta Bowl") {
			price = 229.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Salad Bowl") {
			price = 149.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Salad Bowl") {
			price = 199.00 * quantity;
			return price;
		}
		else if (foodName == "Paneer Salad Bowl") {
			price = 179.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Breakfast Combo") {
			price = 129.00 * quantity;
			return price;
		}
		else if (foodName == "Egg Breakfast Combo") {
			price = 149.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Breakfast Combo") {
			price = 179.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Club Sandwich") {
			price = 139.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Club Sandwich") {
			price = 189.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Stuffed Paratha") {
			price = 99.00 * quantity;
			return price;
		}
		else if (foodName == "Paneer Stuffed Paratha") {
			price = 129.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Stuffed Paratha") {
			price = 169.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Combo Feast") {
			price = 199.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Combo Feast") {
			price = 269.00 * quantity;
			return price;
		}
		else if (foodName == "Paneer Combo Feast") {
			price = 229.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Cheese Melt") {
			price = 159.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Cheese Melt") {
			price = 199.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Party Pack") {
			price = 299.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Party Pack") {
			price = 399.00 * quantity;
			return price;
		}
		else if (foodName == "Paneer Party Pack") {
			price = 349.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Supreme Feast") {
			price = 279.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Supreme Feast") {
			price = 429.00 * quantity;
			return price;
		}
		else {
			System.out.println("No food found!");
		}

		return price;
	}
}
