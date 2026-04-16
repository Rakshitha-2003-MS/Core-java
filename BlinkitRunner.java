class BlinkitRunner{
     
	public static void main(String[] args){
	    System.out.println("----Main Started----");
		 
		Blinkit blinkit = new Blinkit();
		 
		BlinkitOrder firstOrder = new BlinkitOrder();
		firstOrder.setOrderId(1001);
		firstOrder.setItemName("Brown Bread");
		firstOrder.setCategory("Bakery");
		firstOrder.setQuantity("1 Pack");
		firstOrder.setDeliveryTime("8 mins");
		firstOrder.setPrice(45.0);
		firstOrder.setStoreLocation("Koramangala");
		firstOrder.setStatus("Delivered");
		boolean firstAdded = blinkit.addOrder(firstOrder);
		System.out.println(firstAdded);

		BlinkitOrder secondOrder = new BlinkitOrder();
		secondOrder.setOrderId(1002);
		secondOrder.setItemName("Whole Milk");
		secondOrder.setCategory("Dairy");
		secondOrder.setQuantity("1 Litre");
		secondOrder.setDeliveryTime("6 mins");
		secondOrder.setPrice(65.0);
		secondOrder.setStoreLocation("Indiranagar");
		secondOrder.setStatus("Delivered");
		boolean secondAdded = blinkit.addOrder(secondOrder);
		System.out.println(secondAdded);

		BlinkitOrder thirdOrder = new BlinkitOrder();
		thirdOrder.setOrderId(1003);
		thirdOrder.setItemName("Potato Chips");
		thirdOrder.setCategory("Snacks");
		thirdOrder.setQuantity("1 Pack");
		thirdOrder.setDeliveryTime("9 mins");
		thirdOrder.setPrice(25.0);
		thirdOrder.setStoreLocation("Koramangala");
		thirdOrder.setStatus("Delivered");
		boolean thirdAdded = blinkit.addOrder(thirdOrder);
		System.out.println(thirdAdded);

		BlinkitOrder fourthOrder = new BlinkitOrder();
		fourthOrder.setOrderId(1004);
		fourthOrder.setItemName("Fresh Eggs");
		fourthOrder.setCategory("Dairy");
		fourthOrder.setQuantity("6 Nos");
		fourthOrder.setDeliveryTime("7 mins");
		fourthOrder.setPrice(48.0);
		fourthOrder.setStoreLocation("Jayanagar");
		fourthOrder.setStatus("Delivered");
		boolean fourthAdded = blinkit.addOrder(fourthOrder);
		System.out.println(fourthAdded);

		BlinkitOrder fifthOrder = new BlinkitOrder();
		fifthOrder.setOrderId(1005);
		fifthOrder.setItemName("Toilet Soap");
		fifthOrder.setCategory("Personal Care");
		fifthOrder.setQuantity("1 Nos");
		fifthOrder.setDeliveryTime("5 mins");
		fifthOrder.setPrice(35.0);
		fifthOrder.setStoreLocation("Indiranagar");
		fifthOrder.setStatus("Delivered");
		boolean fifthAdded = blinkit.addOrder(fifthOrder);
		System.out.println(fifthAdded);

		BlinkitOrder sixthOrder = new BlinkitOrder();
		sixthOrder.setOrderId(1006);
		sixthOrder.setItemName("Cold Drink");
		sixthOrder.setCategory("Beverages");
		sixthOrder.setQuantity("1 Bottle");
		sixthOrder.setDeliveryTime("10 mins");
		sixthOrder.setPrice(40.0);
		sixthOrder.setStoreLocation("Koramangala");
		sixthOrder.setStatus("Delivered");
		boolean sixthAdded = blinkit.addOrder(sixthOrder);
		System.out.println(sixthAdded);

		BlinkitOrder seventhOrder = new BlinkitOrder();
		seventhOrder.setOrderId(1007);
		seventhOrder.setItemName("Butter");
		seventhOrder.setCategory("Dairy");
		seventhOrder.setQuantity("200g");
		seventhOrder.setDeliveryTime("6 mins");
		seventhOrder.setPrice(85.0);
		seventhOrder.setStoreLocation("Jayanagar");
		seventhOrder.setStatus("Delivered");
		boolean seventhAdded = blinkit.addOrder(seventhOrder);
		System.out.println(seventhAdded);

		BlinkitOrder eighthOrder = new BlinkitOrder();
		eighthOrder.setOrderId(1008);
		eighthOrder.setItemName("Wheat Flour");
		eighthOrder.setCategory("Staples");
		eighthOrder.setQuantity("1 Kg");
		eighthOrder.setDeliveryTime("8 mins");
		eighthOrder.setPrice(75.0);
		eighthOrder.setStoreLocation("Indiranagar");
		eighthOrder.setStatus("Delivered");
		boolean eighthAdded = blinkit.addOrder(eighthOrder);
		System.out.println(eighthAdded);

		BlinkitOrder ninthOrder = new BlinkitOrder();
		ninthOrder.setOrderId(1009);
		ninthOrder.setItemName("Shampoo");
		ninthOrder.setCategory("Personal Care");
		ninthOrder.setQuantity("1 Nos");
		ninthOrder.setDeliveryTime("7 mins");
		ninthOrder.setPrice(120.0);
		ninthOrder.setStoreLocation("Koramangala");
		ninthOrder.setStatus("Delivered");
		boolean ninthAdded = blinkit.addOrder(ninthOrder);
		System.out.println(ninthAdded);

		BlinkitOrder tenthOrder = new BlinkitOrder();
		tenthOrder.setOrderId(1010);
		tenthOrder.setItemName("Cooking Oil");
		tenthOrder.setCategory("Staples");
		tenthOrder.setQuantity("1 Litre");
		tenthOrder.setDeliveryTime("9 mins");
		tenthOrder.setPrice(195.0);
		tenthOrder.setStoreLocation("Jayanagar");
		tenthOrder.setStatus("Delivered");
		boolean tenthAdded = blinkit.addOrder(tenthOrder);
		System.out.println(tenthAdded);

		BlinkitOrder eleventhOrder = new BlinkitOrder();
		eleventhOrder.setOrderId(1011);
		eleventhOrder.setItemName("Rice");
		eleventhOrder.setCategory("Staples");
		eleventhOrder.setQuantity("5 Kg");
		eleventhOrder.setDeliveryTime("12 mins");
		eleventhOrder.setPrice(420.0);
		eleventhOrder.setStoreLocation("Indiranagar");
		eleventhOrder.setStatus("Delivered");
		boolean eleventhAdded = blinkit.addOrder(eleventhOrder);
		System.out.println(eleventhAdded);

		BlinkitOrder twelfthOrder = new BlinkitOrder();
		twelfthOrder.setOrderId(1012);
		twelfthOrder.setItemName("Orange Juice");
		twelfthOrder.setCategory("Beverages");
		twelfthOrder.setQuantity("1 Litre");
		twelfthOrder.setDeliveryTime("6 mins");
		twelfthOrder.setPrice(95.0);
		twelfthOrder.setStoreLocation("Koramangala");
		twelfthOrder.setStatus("Delivered");
		boolean twelfthAdded = blinkit.addOrder(twelfthOrder);
		System.out.println(twelfthAdded);

		BlinkitOrder thirteenthOrder = new BlinkitOrder();
		thirteenthOrder.setOrderId(1013);
		thirteenthOrder.setItemName("Biscuits");
		thirteenthOrder.setCategory("Snacks");
		thirteenthOrder.setQuantity("1 Pack");
		thirteenthOrder.setDeliveryTime("5 mins");
		thirteenthOrder.setPrice(22.0);
		thirteenthOrder.setStoreLocation("Jayanagar");
		thirteenthOrder.setStatus("Delivered");
		boolean thirteenthAdded = blinkit.addOrder(thirteenthOrder);
		System.out.println(thirteenthAdded);

		BlinkitOrder fourteenthOrder = new BlinkitOrder();
		fourteenthOrder.setOrderId(1014);
		fourteenthOrder.setItemName("Toothpaste");
		fourteenthOrder.setCategory("Personal Care");
		fourteenthOrder.setQuantity("1 Nos");
		fourteenthOrder.setDeliveryTime("8 mins");
		fourteenthOrder.setPrice(80.0);
		fourteenthOrder.setStoreLocation("Indiranagar");
		fourteenthOrder.setStatus("Delivered");
		boolean fourteenthAdded = blinkit.addOrder(fourteenthOrder);
		System.out.println(fourteenthAdded);

		BlinkitOrder fifteenthOrder = new BlinkitOrder();
		fifteenthOrder.setOrderId(1015);
		fifteenthOrder.setItemName("Bananas");
		fifteenthOrder.setCategory("Fruits");
		fifteenthOrder.setQuantity("6 Nos");
		fifteenthOrder.setDeliveryTime("7 mins");
		fifteenthOrder.setPrice(50.0);
		fifteenthOrder.setStoreLocation("Koramangala");
		fifteenthOrder.setStatus("Delivered");
		boolean fifteenthAdded = blinkit.addOrder(fifteenthOrder);
		System.out.println(fifteenthAdded);

		BlinkitOrder sixteenthOrder = new BlinkitOrder();
		sixteenthOrder.setOrderId(1016);
		sixteenthOrder.setItemName("Tomatoes");
		sixteenthOrder.setCategory("Vegetables");
		sixteenthOrder.setQuantity("1 Kg");
		sixteenthOrder.setDeliveryTime("8 mins");
		sixteenthOrder.setPrice(30.0);
		sixteenthOrder.setStoreLocation("Jayanagar");
		sixteenthOrder.setStatus("Delivered");
		boolean sixteenthAdded = blinkit.addOrder(sixteenthOrder);
		System.out.println(sixteenthAdded);

		BlinkitOrder seventeenthOrder = new BlinkitOrder();
		seventeenthOrder.setOrderId(1017);
		seventeenthOrder.setItemName("Chicken Masala");
		seventeenthOrder.setCategory("Spices");
		seventeenthOrder.setQuantity("100g");
		seventeenthOrder.setDeliveryTime("9 mins");
		seventeenthOrder.setPrice(60.0);
		seventeenthOrder.setStoreLocation("Indiranagar");
		seventeenthOrder.setStatus("Delivered");
		boolean seventeenthAdded = blinkit.addOrder(seventeenthOrder);
		System.out.println(seventeenthAdded);

		BlinkitOrder eighteenthOrder = new BlinkitOrder();
		eighteenthOrder.setOrderId(1018);
		eighteenthOrder.setItemName("Ice Cream");
		eighteenthOrder.setCategory("Frozen");
		eighteenthOrder.setQuantity("500ml");
		eighteenthOrder.setDeliveryTime("6 mins");
		eighteenthOrder.setPrice(180.0);
		eighteenthOrder.setStoreLocation("Koramangala");
		eighteenthOrder.setStatus("Delivered");
		boolean eighteenthAdded = blinkit.addOrder(eighteenthOrder);
		System.out.println(eighteenthAdded);

		BlinkitOrder nineteenthOrder = new BlinkitOrder();
		nineteenthOrder.setOrderId(1019);
		nineteenthOrder.setItemName("Paneer");
		nineteenthOrder.setCategory("Dairy");
		nineteenthOrder.setQuantity("200g");
		nineteenthOrder.setDeliveryTime("7 mins");
		nineteenthOrder.setPrice(95.0);
		nineteenthOrder.setStoreLocation("Jayanagar");
		nineteenthOrder.setStatus("Delivered");
		boolean nineteenthAdded = blinkit.addOrder(nineteenthOrder);
		System.out.println(nineteenthAdded);

		blinkit.getOrderDetails();
	
		System.out.println("----Main Ended----");
	}
}