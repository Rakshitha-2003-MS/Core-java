class Dominos {
	public static double search(String foodName) {

		double price = 0.0;

		if (foodName == "Indi Tandoori Paneer Pizza") {
			price = 389.00;
			return price;
		}
		else if (foodName == "Indi Chicken Tikka Pizza") {
			price = 419.00;
			return price;
		}
		else if (foodName == "Mexican Green Wave") {
			price = 299.00;
			return price;
		}
		else if (foodName == "Deluxe Veggie Pizza") {
			price = 319.00;
			return price;
		}
		else if (foodName == "Chicken Fiesta Pizza") {
			price = 349.00;
			return price;
		}
		else if (foodName == "Pepper Barbecue Chicken") {
			price = 359.00;
			return price;
		}
		else if (foodName == "Veggie Paradise") {
			price = 279.00;
			return price;
		}
		else if (foodName == "Chicken Golden Delight") {
			price = 369.00;
			return price;
		}
		else if (foodName == "Paneer Zingy Parcel") {
			price = 109.00;
			return price;
		}
		else if (foodName == "Chicken Zingy Parcel") {
			price = 119.00;
			return price;
		}
		else if (foodName == "Cheese Jalapeno Dip") {
			price = 49.00;
			return price;
		}
		else if (foodName == "Classic Garlic Breadsticks") {
			price = 129.00;
			return price;
		}
		else if (foodName == "Stuffed Chicken Bread") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Veg Pasta Italiano") {
			price = 169.00;
			return price;
		}
		else if (foodName == "Chicken Pasta Italiano") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Taco Fiesta Pizza") {
			price = 339.00;
			return price;
		}
		else if (foodName == "Paneer & Onion Pizza") {
			price = 289.00;
			return price;
		}
		else if (foodName == "Chicken Pepperoni Feast") {
			price = 429.00;
			return price;
		}
		else if (foodName == "Veg Double Cheese Pizza") {
			price = 319.00;
			return price;
		}
		else if (foodName == "Chicken Sausage Delight") {
			price = 349.00;
			return price;
		}
		else if (foodName == "Corn & Cheese Pizza") {
			price = 259.00;
			return price;
		}
		else if (foodName == "Paneer Makhani Feast") {
			price = 359.00;
			return price;
		}
		else if (foodName == "Spicy Chicken Supreme") {
			price = 399.00;
			return price;
		}
		else if (foodName == "Veg Loaded Pizza") {
			price = 329.00;
			return price;
		}
		else if (foodName == "BBQ Chicken Feast") {
			price = 419.00;
			return price;
		}
		else if (foodName == "Cheese Burst Farmhouse") {
			price = 449.00;
			return price;
		}
		else if (foodName == "Veggie Crunch Pizza") {
			price = 309.00;
			return price;
		}
		else if (foodName == "Chicken Delight Pizza") {
			price = 379.00;
			return price;
		}
		else if (foodName == "Paneer Supreme Pizza") {
			price = 349.00;
			return price;
		}
		else if (foodName == "Cheesy Spinach Pizza") {
			price = 299.00;
			return price;
		}
		else if (foodName == "Chicken Overload Pizza") {
			price = 459.00;
			return price;
		}
		else if (foodName == "Veg Volcano Pizza") {
			price = 339.00;
			return price;
		}
		else if (foodName == "Chicken Volcano Pizza") {
			price = 389.00;
			return price;
		}
		else if (foodName == "Paneer Tikka Stuffed Bread") {
			price = 219.00;
			return price;
		}
		else if (foodName == "Chicken Tikka Stuffed Bread") {
			price = 239.00;
			return price;
		}
		else if (foodName == "Cheese Corn Garlic Bread") {
			price = 159.00;
			return price;
		}
		else if (foodName == "Chocolate Lava Supreme") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Butterscotch Mousse Cake") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Choco Truffle Cake") {
			price = 219.00;
			return price;
		}
		else if (foodName == "Veg Cheese Shots") {
			price = 129.00;
			return price;
		}
		else if (foodName == "Chicken Cheese Shots") {
			price = 159.00;
			return price;
		}
		else if (foodName == "Paneer Delight Pizza") {
			price = 329.00;
			return price;
		}
		else if (foodName == "Smoked BBQ Paneer") {
			price = 359.00;
			return price;
		}
		else if (foodName == "Classic Margherita Feast") {
			price = 269.00;
			return price;
		}
		else if (foodName == "Golden Corn Pizza") {
			price = 249.00;
			return price;
		}
		else if (foodName == "Spicy Jalapeno Pizza") {
			price = 289.00;
			return price;
		}
		else if (foodName == "Chicken Tandoori Feast") {
			price = 429.00;
			return price;
		}
		else if (foodName == "Veggie Cheese Burst") {
			price = 399.00;
			return price;
		}
		else if (foodName == "Chicken Cheese Burst") {
			price = 449.00;
			return price;
		}
		else if (foodName == "Cheesy Garlic Rolls") {
			price = 139.00;
			return price;
		}
		else if (foodName == "Paneer Corn Feast") {
			price = 319.00;
			return price;
		}
		else if (foodName == "Ultimate Chicken Feast") {
			price = 469.00;
			return price;
		}
		else if (foodName == "Veggie Italiano Pizza") {
			price = 299.00;
			return price;
		}
		else if (foodName == "Chicken Italiano Pizza") {
			price = 359.00;
			return price;
		}
		else {
			System.out.println("No food found!");
		}
		return price;
	}
	
	public static double search(String foodName, int quantity) {

		double price = 0.0;

		if (foodName == "Indi Tandoori Paneer Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Indi Chicken Tikka Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Mexican Green Wave") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Deluxe Veggie Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Fiesta Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Pepper Barbecue Chicken") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Veggie Paradise") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Golden Delight") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Paneer Zingy Parcel") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Zingy Parcel") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Cheese Jalapeno Dip") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Classic Garlic Breadsticks") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Stuffed Chicken Bread") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Veg Pasta Italiano") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Pasta Italiano") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Taco Fiesta Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Paneer & Onion Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Pepperoni Feast") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Veg Double Cheese Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Sausage Delight") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Corn & Cheese Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Paneer Makhani Feast") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Spicy Chicken Supreme") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Veg Loaded Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "BBQ Chicken Feast") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Cheese Burst Farmhouse") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Veggie Crunch Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Delight Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Paneer Supreme Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Cheesy Spinach Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Overload Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Veg Volcano Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Volcano Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Paneer Tikka Stuffed Bread") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Tikka Stuffed Bread") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Cheese Corn Garlic Bread") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chocolate Lava Supreme") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Butterscotch Mousse Cake") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Choco Truffle Cake") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Veg Cheese Shots") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Cheese Shots") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Paneer Delight Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Smoked BBQ Paneer") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Classic Margherita Feast") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Golden Corn Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Spicy Jalapeno Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Tandoori Feast") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Veggie Cheese Burst") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Cheese Burst") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Cheesy Garlic Rolls") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Paneer Corn Feast") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Ultimate Chicken Feast") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Veggie Italiano Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else if (foodName == "Chicken Italiano Pizza") {
			price = search(foodName) * quantity;
			return price;
		}
		else {
			System.out.println("No food found!");
		}
		return price;
	}
}


