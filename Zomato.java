class Zomato{
	public static double search(String foodName){
		
		double price = 0.0;
		
		if(foodName == "Chicken Biryani") {
			price=249.00;
			return price;
		}else if(foodName == "Shahi Paneer") {
			price=169.00;
			return price;
		}else if(foodName == "Masala Dose") {
			price=70.00;
			return price;
		}else if(foodName == "Chicken manchurian") {
			price=179.00;
			return price;
		}else if(foodName == "Mushroom Biryani") {
			price=199.00;
		}
		else if (foodName == "Mutton Biryani") {
			price = 329.00;
			return price;
		}
		else if (foodName == "Veg Biryani") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Paneer Biryani") {
			price = 209.00;
			return price;
		}
		else if (foodName == "Shahi Paneer") {
			price = 169.00;
			return price;
		}
		else if (foodName == "Butter Chicken") {
			price = 279.00;
			return price;
		}
		else if (foodName == "Palak Paneer") {
			price = 159.00;
			return price;
		}
		else if (foodName == "Dal Tadka") {
			price = 129.00;
			return price;
		}
		else if (foodName == "Jeera Rice") {
			price = 99.00;
			return price;
		}
		else if (foodName == "Fried Rice") {
			price = 139.00;
			return price;
		}
		else if (foodName == "Chicken Fried Rice") {
			price = 179.00;
			return price;
		}
		else if (foodName == "Veg Noodles") {
			price = 119.00;
			return price;
		}
		else if (foodName == "Chicken Noodles") {
			price = 159.00;
			return price;
		}
		else if (foodName == "Gobi Manchurian") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Chicken Manchurian") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Masala Dosa") {
			price = 70.00;
			return price;
		}
		else if (foodName == "Plain Dosa") {
			price = 50.00;
			return price;
		}
		else if (foodName == "Rava Dosa") {
			price = 85.00;
			return price;
		}
		else if (foodName == "Idli") {
			price = 40.00;
			return price;
		}
		else if (foodName == "Vada") {
			price = 35.00;
			return price;
		}
		else if (foodName == "Sambar Rice") {
			price = 90.00;
			return price;
		}
		else if (foodName == "Curd Rice") {
			price = 80.00;
			return price;
		}
		else if (foodName == "Pulao") {
			price = 120.00;
			return price;
		}
		else if (foodName == "Rajma Chawal") {
			price = 150.00;
			return price;
		}
		else if (foodName == "Chole Bhature") {
			price = 110.00;
			return price;
		}
		else if (foodName == "Poori Bhaji") {
			price = 95.00;
			return price;
		}
		else if (foodName == "Aloo Paratha") {
			price = 85.00;
			return price;
		}
		else if (foodName == "Paneer Paratha") {
			price = 120.00;
			return price;
		}
		else if (foodName == "Chicken Roll") {
			price = 130.00;
			return price;
		}
		else if (foodName == "Veg Roll") {
			price = 100.00;
			return price;
		}
		else if (foodName == "Cheese Burger") {
			price = 150.00;
			return price;
		}
		else if (foodName == "Chicken Burger") {
			price = 170.00;
			return price;
		}
		else if (foodName == "Veg Sandwich") {
			price = 90.00;
			return price;
		}
		else if (foodName == "Grilled Sandwich") {
			price = 110.00;
			return price;
		}
		else if (foodName == "Margherita Pizza") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Farmhouse Pizza") {
			price = 299.00;
			return price;
		}
		else if (foodName == "Pepperoni Pizza") {
			price = 349.00;
			return price;
		}
		else if (foodName == "White Pasta") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Red Pasta") {
			price = 179.00;
			return price;
		}
		else if (foodName == "Cold Coffee") {
			price = 120.00;
			return price;
		}
		else if (foodName == "Milkshake") {
			price = 140.00;
			return price;
		}
		else if (foodName == "Mojito") {
			price = 110.00;
			return price;
		}
		else if (foodName == "Ice Cream") {
			price = 90.00;
			return price;
		}
		else if (foodName == "Brownie") {
			price = 130.00;
			return price;
		}
		else if (foodName == "Gulab Jamun") {
			price = 60.00;
			return price;
		}
		else if (foodName == "Rasgulla") {
			price = 55.00;
			return price;
		}
		else if (foodName == "Jalebi") {
			price = 70.00;
			return price;
		}
		else if (foodName == "Kheer") {
			price = 80.00;
			return price;
		}
		else if (foodName == "Lassi") {
			price = 75.00;
			return price;
		}
		else if (foodName == "Tea") {
			price = 20.00;
			return price;
		}
		else if (foodName == "Coffee") {
			price = 30.00;
			return price;
		}
		else if (foodName == "Hot Chocolate") {
			price = 150.00;
			return price;
		}
		else if (foodName == "Nachos") {
			price = 160.00;
			return price;
		}
		else if (foodName == "French Fries") {
			price = 120.00;
			return price;
		}
		else if (foodName == "Tacos") {
			price = 200.00;
			return price;
		}
		else {
			System.out.println("No food Name found!");
		}

		return price;
	}
	
	public static double search(String foodName, int quantity) {

    double price = search(foodName);

    return price * quantity;
}
}
