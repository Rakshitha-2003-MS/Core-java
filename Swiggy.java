class Swiggy {
	public static double search(String foodName) {

		double price = 0.0;

		if (foodName == "Andhra Chicken Curry") {
			price = 289.00;
			return price;
		}
		else if (foodName == "Chettinad Chicken") {
			price = 309.00;
			return price;
		}
		else if (foodName == "Malai Kofta") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Kashmiri Pulao") {
			price = 179.00;
			return price;
		}
		else if (foodName == "Veg Hakka Noodles") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Chicken Hakka Noodles") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Paneer Butter Masala") {
			price = 219.00;
			return price;
		}
		else if (foodName == "Egg Fried Rice") {
			price = 159.00;
			return price;
		}
		else if (foodName == "Mysore Pak") {
			price = 99.00;
			return price;
		}
		else if (foodName == "Badam Milk") {
			price = 120.00;
			return price;
		}
		else if (foodName == "Chicken 65") {
			price = 229.00;
			return price;
		}
		else if (foodName == "Veg Manchow Soup") {
			price = 139.00;
			return price;
		}
		else if (foodName == "Chicken Manchow Soup") {
			price = 159.00;
			return price;
		}
		else if (foodName == "Paneer Fried Rice") {
			price = 169.00;
			return price;
		}
		else if (foodName == "Ghee Roast Dosa") {
			price = 110.00;
			return price;
		}
		else if (foodName == "Set Dosa") {
			price = 90.00;
			return price;
		}
		else if (foodName == "Pesarattu") {
			price = 85.00;
			return price;
		}
		else if (foodName == "Bisi Bele Bath") {
			price = 130.00;
			return price;
		}
		else if (foodName == "Tomato Bath") {
			price = 120.00;
			return price;
		}
		else if (foodName == "Lemon Rice") {
			price = 95.00;
			return price;
		}
		else if (foodName == "Coconut Rice") {
			price = 100.00;
			return price;
		}
		else if (foodName == "Mango Shake") {
			price = 140.00;
			return price;
		}
		else if (foodName == "Black Forest Cake") {
			price = 220.00;
			return price;
		}
		else if (foodName == "White Forest Cake") {
			price = 210.00;
			return price;
		}
		else if (foodName == "Chicken Lollipop") {
			price = 249.00;
			return price;
		}
		else if (foodName == "Veg Cutlet") {
			price = 80.00;
			return price;
		}
		else if (foodName == "Chicken Cutlet") {
			price = 110.00;
			return price;
		}
		else if (foodName == "Veg Puff") {
			price = 35.00;
			return price;
		}
		else if (foodName == "Egg Puff") {
			price = 40.00;
			return price;
		}
		else if (foodName == "Chicken Puff") {
			price = 50.00;
			return price;
		}
		else if (foodName == "Paneer Wrap") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Chicken Wrap") {
			price = 169.00;
			return price;
		}
		else if (foodName == "Veg Taco") {
			price = 119.00;
			return price;
		}
		else if (foodName == "Chicken Taco") {
			price = 139.00;
			return price;
		}
		else if (foodName == "BBQ Wings") {
			price = 259.00;
			return price;
		}
		else if (foodName == "Honey Chilli Potato") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Veg Platter") {
			price = 249.00;
			return price;
		}
		else if (foodName == "Non Veg Platter") {
			price = 399.00;
			return price;
		}
		else if (foodName == "Pineapple Juice") {
			price = 90.00;
			return price;
		}
		else if (foodName == "Watermelon Juice") {
			price = 80.00;
			return price;
		}
		else if (foodName == "Orange Juice") {
			price = 85.00;
			return price;
		}
		else if (foodName == "Cold Badam Shake") {
			price = 160.00;
			return price;
		}
		else if (foodName == "Chocolate Donut") {
			price = 70.00;
			return price;
		}
		else if (foodName == "Strawberry Donut") {
			price = 75.00;
			return price;
		}
		else if (foodName == "Veg Pizza Slice") {
			price = 99.00;
			return price;
		}
		else if (foodName == "Chicken Pizza Slice") {
			price = 129.00;
			return price;
		}
		else if (foodName == "Veg Nachos") {
			price = 159.00;
			return price;
		}
		else if (foodName == "Chicken Nachos") {
			price = 189.00;
			return price;
		}
		else if (foodName == "Schezwan Fried Rice") {
			price = 179.00;
			return price;
		}
		else if (foodName == "Veg Dumplings") {
			price = 119.00;
			return price;
		}
		else if (foodName == "Chicken Dumplings") {
			price = 149.00;
			return price;
		}
		else if (foodName == "Mutton Rogan Josh") {
			price = 349.00;
			return price;
		}
		else if (foodName == "Paneer Lababdar") {
			price = 229.00;
			return price;
		}
		else if (foodName == "Veg Kolhapuri") {
			price = 199.00;
			return price;
		}
		else if (foodName == "Chicken Kolhapuri") {
			price = 259.00;
			return price;
		}
		else {
			System.out.println("Food Name not found!");
		}
		return price;
	}

	public static double search(String foodName, int quantity) {

		double price = 0.0;

		if (foodName == "Andhra Chicken Curry") {
			price = 289.*quantity;
			return price;
		}
		else if (foodName == "Chettinad Chicken") {
			price=309.00*quantity;
			return price;
		}
		else if (foodName == "Malai Kofta") {
			price=199.00*quantity;
			return price;
		}
		else if (foodName == "Kashmiri Pulao") {
			price=179.00*quantity;
			return price;
		}
		else if (foodName == "Veg Hakka Noodles") {
			price=149.00*quantity;
			return price;
		}
		else if (foodName == "Chicken Hakka Noodles") {
			price=189.00*quantity;
			return price;
		}
		else if (foodName == "Paneer Butter Masala") {
			price=219.00*quantity;
			return price;
		}
		else if (foodName == "Egg Fried Rice") {
			price=159.00*quantity;
			return price;
		}
		else if (foodName == "Mysore Pak") {
			price=99.00*quantity;
			return price;
		}
		else if (foodName == "Badam Milk") {
			price=120.00*quantity;
			return price;
		}
		else if (foodName == "Chicken 65") {
			price=229.00*quantity;
			return price;
		}
		else if (foodName == "Veg Manchow Soup") {
			price=139.00*quantity;
			return price;
		}
		else if (foodName == "Chicken Manchow Soup") {
			price=159.00*quantity;
			return price;
		}
		else if (foodName == "Paneer Fried Rice") {
			price=169.00*quantity;
			return price;
		}
		else if (foodName == "Ghee Roast Dosa") {
			price=110.00*quantity;
			return price;
		}
		else if (foodName == "Set Dosa") {
			price=90.00*quantity;
			return price;
		}
		else if (foodName == "Pesarattu") {
			price=85.00*quantity;
			return price;
		}
		else if (foodName == "Bisi Bele Bath") {
			price=130.00*quantity;
			return price;
		}
		else if (foodName == "Tomato Bath") {
			price=120.00*quantity;
			return price;
		}
		else if (foodName == "Lemon Rice") {
			price=95.00*quantity;
			return price;
		}
		else if (foodName == "Coconut Rice") {
			price=100.00*quantity;
			return price;
		}
		else if (foodName == "Mango Shake") {
			price=140.00*quantity;
			return price;
		}
		else if (foodName == "Black Forest Cake") {
			price=220.00*quantity;
			return price;
		}
		else if (foodName == "White Forest Cake") {
			price=210.00*quantity;
			return price;
		}
		else if (foodName == "Chicken Lollipop") {
			price=249.00*quantity;
			return price;
		}
		else if (foodName == "Veg Cutlet") {
			price=80.00*quantity;
			return price;
		}
		else if (foodName == "Chicken Cutlet") {
			price=110.00*quantity;
			return price;
		}
		else if (foodName == "Veg Puff") {
			price=35.00*quantity;
			return price;
		}
		else if (foodName == "Egg Puff") {
			price=40.00*quantity;
			return price;
		}
		else if (foodName == "Chicken Puff") {
			price=50.00*quantity;
			return price;
		}
		else if (foodName == "Paneer Wrap") {
			price=149.00*quantity;
			return price;
		}
		else if (foodName == "Chicken Wrap") {
			price=169.00*quantity;
			return price;
		}
		else if (foodName == "Veg Taco") {
			price=119.00*quantity;
			return price;
		}
		else if (foodName == "Chicken Taco") {
			price=139.00*quantity;
			return price;
		}
		else if (foodName == "BBQ Wings") {
			price=259.00*quantity;
			return price;
		}
		else if (foodName == "Honey Chilli Potato") {
			price=149.00*quantity;
			return price;
		}
		else if (foodName == "Veg Platter") {
			price=249.00*quantity;
			return price;
		}
		else if (foodName == "Non Veg Platter") {
			price=399.00*quantity;
			return price;
		}
		else if (foodName == "Pineapple Juice") {
			price=90.00*quantity;
			return price;
		}
		else if (foodName == "Watermelon Juice") {
			price=80.00*quantity;
			return price;
		}
		else if (foodName == "Orange Juice") {
			price=85.00*quantity;
			return price;
		}
		else if (foodName == "Cold Badam Shake") {
			price=160.00*quantity;
			return price;
		}
		else if (foodName == "Chocolate Donut") {
			price=70.00*quantity;
			return price;
		}
		else if (foodName == "Strawberry Donut") {
			price=75.00*quantity;
			return price;
		}
		else if (foodName == "Veg Pizza Slice") {
			price=99.00*quantity;
			return price;
		}
		else if (foodName == "Chicken Pizza Slice") {
			price=129.00*quantity;
			return price;
		}
		else if (foodName == "Veg Nachos") {
			price=159.00*quantity;
			return price;
		}
		else if (foodName == "Chicken Nachos") {
			price=189.00*quantity;
			return price;
		}
		else if (foodName == "Schezwan Fried Rice") {
			price=179.00*quantity;
			return price;
		}
		else if (foodName == "Veg Dumplings") {
			price=119.00*quantity;
			return price;
		}
		else if (foodName == "Chicken Dumplings") {
			price=149.00*quantity;
			return price;
		}
		else if (foodName == "Mutton Rogan Josh") {
			price=349.00*quantity;
			return price;
		}
		else if (foodName == "Paneer Lababdar") {
			price=229.00*quantity;
			return price;
		}
		else if (foodName == "Veg Kolhapuri") {
			price=199.00*quantity;
			return price;
		}
		else if (foodName == "Chicken Kolhapuri") {
			price=259.00*quantity;
			return price;
		}
		else {
			System.out.println("Food Name not found!");
		}
		return price;
	}
}
