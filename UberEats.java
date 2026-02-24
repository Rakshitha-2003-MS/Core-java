class UberEats {
	public static double search(String foodName) {

		double price = 0.0;

		if (foodName == "BBQ Paneer Pizza") {
			price = 319.00;
			return price;
		}
		else if (foodName == "Smoked Chicken Pizza") {
			price = 359.00;
			return price;
		}
		else if (foodName == "Peri Peri Chicken Burger") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Double Cheese Burger") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Veg Quesadilla") {
			price = 179.00;
			return price;
		}
		else if (foodName == "Chicken Quesadilla") {
			price = 219.00;
			return price;
		}
		else if (foodName == "Loaded Nacho Platter") {
			price = 249.00;
			return price;
		}
		else if (foodName == "Avocado Salad") {
			price = 209.00;
			return price;
		}
		else if (foodName == "Grilled Fish Steak") {
			price = 399.00;
			return price;
		}
		else if (foodName == "Herb Rice Bowl") {
			price = 169.00;
			return price;
		}
		else if (foodName == "Teriyaki Chicken Bowl") {
			price = 279.00;
			return price;
		}
		else if (foodName == "Thai Green Curry Veg") {
			price = 229.00;
			return price;
		}
		else if (foodName == "Thai Red Curry Chicken") {
			price = 299.00;
			return price;
		}
		else if (foodName == "Sushi Veg Roll") {
			price = 259.00;
			return price;
		}
		else if (foodName == "Sushi Chicken Roll") {
			price = 299.00;
			return price;
		}
		else if (foodName == "Ramen Veg") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Ramen Chicken") {
			price = 229.00;
			return price;
		}
		else if (foodName == "Korean Fried Chicken") {
			price = 349.00;
			return price;
		}
		else if (foodName == "Veg Bibimbap") {
			price = 219.00;
			return price;
		}
		else if (foodName == "Chicken Bibimbap") {
			price = 269.00;
			return price;
		}
		else if (foodName == "Pesto Pasta") {
			price = 239.00;
			return price;
		}
		else if (foodName == "Arrabbiata Pasta") {
			price = 219.00;
			return price;
		}
		else if (foodName == "Cheese Fondue") {
			price = 329.00;
			return price;
		}
		else if (foodName == "Stuffed Mushrooms") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Chicken Satay") {
			price = 289.00;
			return price;
		}
		else if (foodName == "Veg Satay") {
			price = 229.00;
			return price;
		}
		else if (foodName == "Spinach Corn Sandwich") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Club Sandwich") {
			price = 179.00;
			return price;
		}
		else if (foodName == "Egg Benedict") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Pancake Stack") {
			price = 159.00;
			return price;
		}
		else if (foodName == "Waffle with Syrup") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Blueberry Cheesecake") {
			price = 229.00;
			return price;
		}
		else if (foodName == "Tiramisu") {
			price = 249.00;
			return price;
		}
		else if (foodName == "Chocolate Mousse") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Vanilla Cupcake") {
			price = 89.00;
			return price;
		}
		else if (foodName == "Caramel Custard") {
			price = 119.00;
			return price;
		}
		else if (foodName == "Iced Latte") {
			price = 129.00;
			return price;
		}
		else if (foodName == "Cappuccino") {
			price = 139.00;
			return price;
		}
		else if (foodName == "Espresso Shot") {
			price = 99.00;
			return price;
		}
		else if (foodName == "Matcha Tea") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Peach Iced Tea") {
			price = 119.00;
			return price;
		}
		else if (foodName == "Veg Burrito") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Chicken Burrito") {
			price = 229.00;
			return price;
		}
		else if (foodName == "Loaded Fries Chicken") {
			price = 209.00;
			return price;
		}
		else if (foodName == "Loaded Fries Veg") {
			price = 179.00;
			return price;
		}
		else if (foodName == "Cheese Omelette") {
			price = 119.00;
			return price;
		}
		else if (foodName == "Masala Omelette") {
			price = 109.00;
			return price;
		}
		else if (foodName == "Chicken Croissant") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Veg Croissant") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Granola Bowl") {
			price = 159.00;
			return price;
		}
		else if (foodName == "Protein Salad Bowl") {
			price = 299.00;
			return price;
		}
		else if (foodName == "Butter Garlic Prawns") {
			price = 399.00;
			return price;
		}
		else if (foodName == "Chicken Alfredo") {
			price = 279.00;
			return price;
		}
		else if (foodName == "Veg Alfredo") {
			price = 239.00;
			return price;
		}
		else {
			System.out.println("No food found!");
		}
		return price;
	}
	
	public static double search(String foodName, int quantity) {

		double price = 0.0;

		if (foodName == "BBQ Paneer Pizza") {
			price = 319.00 * quantity;
			return price;
		}
		else if (foodName == "Smoked Chicken Pizza") {
			price = 359.00 * quantity;
			return price;
		}
		else if (foodName == "Peri Peri Chicken Burger") {
			price = 199.00 * quantity;
			return price;
		}
		else if (foodName == "Double Cheese Burger") {
			price = 189.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Quesadilla") {
			price = 179.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Quesadilla") {
			price = 219.00 * quantity;
			return price;
		}
		else if (foodName == "Loaded Nacho Platter") {
			price = 249.00 * quantity;
			return price;
		}
		else if (foodName == "Avocado Salad") {
			price = 209.00 * quantity;
			return price;
		}
		else if (foodName == "Grilled Fish Steak") {
			price = 399.00 * quantity;
			return price;
		}
		else if (foodName == "Herb Rice Bowl") {
			price = 169.00 * quantity;
			return price;
		}
		else if (foodName == "Teriyaki Chicken Bowl") {
			price = 279.00 * quantity;
			return price;
		}
		else if (foodName == "Thai Green Curry Veg") {
			price = 229.00 * quantity;
			return price;
		}
		else if (foodName == "Thai Red Curry Chicken") {
			price = 299.00 * quantity;
			return price;
		}
		else if (foodName == "Sushi Veg Roll") {
			price = 259.00 * quantity;
			return price;
		}
		else if (foodName == "Sushi Chicken Roll") {
			price = 299.00 * quantity;
			return price;
		}
		else if (foodName == "Ramen Veg") {
			price = 189.00 * quantity;
			return price;
		}
		else if (foodName == "Ramen Chicken") {
			price = 229.00 * quantity;
			return price;
		}
		else if (foodName == "Korean Fried Chicken") {
			price = 349.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Bibimbap") {
			price = 219.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Bibimbap") {
			price = 269.00 * quantity;
			return price;
		}
		else if (foodName == "Pesto Pasta") {
			price = 239.00 * quantity;
			return price;
		}
		else if (foodName == "Arrabbiata Pasta") {
			price = 219.00 * quantity;
			return price;
		}
		else if (foodName == "Cheese Fondue") {
			price = 329.00 * quantity;
			return price;
		}
		else if (foodName == "Stuffed Mushrooms") {
			price = 199.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Satay") {
			price = 289.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Satay") {
			price = 229.00 * quantity;
			return price;
		}
		else if (foodName == "Spinach Corn Sandwich") {
			price = 149.00 * quantity;
			return price;
		}
		else if (foodName == "Club Sandwich") {
			price = 179.00 * quantity;
			return price;
		}
		else if (foodName == "Egg Benedict") {
			price = 199.00 * quantity;
			return price;
		}
		else if (foodName == "Pancake Stack") {
			price = 159.00 * quantity;
			return price;
		}
		else if (foodName == "Waffle with Syrup") {
			price = 149.00 * quantity;
			return price;
		}
		else if (foodName == "Blueberry Cheesecake") {
			price = 229.00 * quantity;
			return price;
		}
		else if (foodName == "Tiramisu") {
			price = 249.00 * quantity;
			return price;
		}
		else if (foodName == "Chocolate Mousse") {
			price = 189.00 * quantity;
			return price;
		}
		else if (foodName == "Vanilla Cupcake") {
			price = 89.00 * quantity;
			return price;
		}
		else if (foodName == "Caramel Custard") {
			price = 119.00 * quantity;
			return price;
		}
		else if (foodName == "Iced Latte") {
			price = 129.00 * quantity;
			return price;
		}
		else if (foodName == "Cappuccino") {
			price = 139.00 * quantity;
			return price;
		}
		else if (foodName == "Espresso Shot") {
			price = 99.00 * quantity;
			return price;
		}
		else if (foodName == "Matcha Tea") {
			price = 149.00 * quantity;
			return price;
		}
		else if (foodName == "Peach Iced Tea") {
			price = 119.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Burrito") {
			price = 189.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Burrito") {
			price = 229.00 * quantity;
			return price;
		}
		else if (foodName == "Loaded Fries Chicken") {
			price = 209.00 * quantity;
			return price;
		}
		else if (foodName == "Loaded Fries Veg") {
			price = 179.00 * quantity;
			return price;
		}
		else if (foodName == "Cheese Omelette") {
			price = 119.00 * quantity;
			return price;
		}
		else if (foodName == "Masala Omelette") {
			price = 109.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Croissant") {
			price = 189.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Croissant") {
			price = 149.00 * quantity;
			return price;
		}
		else if (foodName == "Granola Bowl") {
			price = 159.00 * quantity;
			return price;
		}
		else if (foodName == "Protein Salad Bowl") {
			price = 299.00 * quantity;
			return price;
		}
		else if (foodName == "Butter Garlic Prawns") {
			price = 399.00 * quantity;
			return price;
		}
		else if (foodName == "Chicken Alfredo") {
			price = 279.00 * quantity;
			return price;
		}
		else if (foodName == "Veg Alfredo") {
			price = 239.00 * quantity;
			return price;
		}
		else {
			System.out.println("No food found!");
		}
		return price;
	}
}
