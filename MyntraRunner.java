class MyntraRunner{
     
	 public static void main(String[] products){
	    System.out.println("----Main Started----");
		 
		Myntra myntra = new Myntra();
		 
		Product firstProduct = new Product();
		firstProduct.setProductId(101);
		firstProduct.setProductName("Printed TShirt");
		firstProduct.setBrand("Roadster");
		firstProduct.setCategory("Men Wear");
		firstProduct.setPrice(599);
		firstProduct.setSize("L");
		firstProduct.setColor("Black");
		boolean productOne = myntra.addProduct(firstProduct);
		System.out.println(productOne);

		Product secondProduct = new Product();
		secondProduct.setProductId(102);
		secondProduct.setProductName("Casual Shoes");
		secondProduct.setBrand("Puma");
		secondProduct.setCategory("Footwear");
		secondProduct.setPrice(2499);
		secondProduct.setSize("8");
		secondProduct.setColor("White");
		boolean productTwo = myntra.addProduct(secondProduct);
		System.out.println(productTwo);

		Product thirdProduct = new Product();
		thirdProduct.setProductId(103);
		thirdProduct.setProductName("Women Kurti");
		thirdProduct.setBrand("Biba");
		thirdProduct.setCategory("Women Wear");
		thirdProduct.setPrice(1299);
		thirdProduct.setSize("M");
		thirdProduct.setColor("Pink");
		boolean productThree = myntra.addProduct(thirdProduct);
		System.out.println(productThree);

		Product fourthProduct = new Product();
		fourthProduct.setProductId(104);
		fourthProduct.setProductName("Blue Jeans");
		fourthProduct.setBrand("Levis");
		fourthProduct.setCategory("Men Wear");
		fourthProduct.setPrice(1899);
		fourthProduct.setSize("32");
		fourthProduct.setColor("Blue");
		boolean productFour = myntra.addProduct(fourthProduct);
		System.out.println(productFour);

		Product fifthProduct = new Product();
		fifthProduct.setProductId(105);
		fifthProduct.setProductName("Floral Dress");
		fifthProduct.setBrand("H&M");
		fifthProduct.setCategory("Women Wear");
		fifthProduct.setPrice(2199);
		fifthProduct.setSize("S");
		fifthProduct.setColor("Red");
		boolean productFive = myntra.addProduct(fifthProduct);
		System.out.println(productFive);

		Product sixthProduct = new Product();
		sixthProduct.setProductId(106);
		sixthProduct.setProductName("Sports Shoes");
		sixthProduct.setBrand("Nike");
		sixthProduct.setCategory("Footwear");
		sixthProduct.setPrice(3999);
		sixthProduct.setSize("9");
		sixthProduct.setColor("Grey");
		boolean productSix = myntra.addProduct(sixthProduct);
		System.out.println(productSix);

		Product seventhProduct = new Product();
		seventhProduct.setProductId(107);
		seventhProduct.setProductName("Leather Wallet");
		seventhProduct.setBrand("WildHorn");
		seventhProduct.setCategory("Accessories");
		seventhProduct.setPrice(799);
		seventhProduct.setSize("Free");
		seventhProduct.setColor("Brown");
		boolean productSeven = myntra.addProduct(seventhProduct);
		System.out.println(productSeven);

		Product eighthProduct = new Product();
		eighthProduct.setProductId(108);
		eighthProduct.setProductName("Analog Watch");
		eighthProduct.setBrand("Fastrack");
		eighthProduct.setCategory("Accessories");
		eighthProduct.setPrice(1599);
		eighthProduct.setSize("Free");
		eighthProduct.setColor("Black");
		boolean productEight = myntra.addProduct(eighthProduct);
		System.out.println(productEight);

		Product ninthProduct = new Product();
		ninthProduct.setProductId(109);
		ninthProduct.setProductName("Handbag");
		ninthProduct.setBrand("Lavie");
		ninthProduct.setCategory("Bags");
		ninthProduct.setPrice(1799);
		ninthProduct.setSize("Medium");
		ninthProduct.setColor("Tan");
		boolean productNine = myntra.addProduct(ninthProduct);
		System.out.println(productNine);

		Product tenthProduct = new Product();
		tenthProduct.setProductId(110);
		tenthProduct.setProductName("Lipstick");
		tenthProduct.setBrand("Maybelline");
		tenthProduct.setCategory("Beauty");
		tenthProduct.setPrice(499);
		tenthProduct.setSize("Free");
		tenthProduct.setColor("Maroon");
		boolean productTen = myntra.addProduct(tenthProduct);
		System.out.println(productTen);

		Product eleventhProduct = new Product();
		eleventhProduct.setProductId(111);
		eleventhProduct.setProductName("Face Wash");
		eleventhProduct.setBrand("Nivea");
		eleventhProduct.setCategory("Beauty");
		eleventhProduct.setPrice(299);
		eleventhProduct.setSize("100ml");
		eleventhProduct.setColor("Blue");
		boolean productEleven = myntra.addProduct(eleventhProduct);
		System.out.println(productEleven);

		Product twelfthProduct = new Product();
		twelfthProduct.setProductId(112);
		twelfthProduct.setProductName("Formal Shirt");
		twelfthProduct.setBrand("Arrow");
		twelfthProduct.setCategory("Men Wear");
		twelfthProduct.setPrice(1499);
		twelfthProduct.setSize("40");
		twelfthProduct.setColor("White");
		boolean productTwelve = myntra.addProduct(twelfthProduct);
		System.out.println(productTwelve);

		Product thirteenthProduct = new Product();
		thirteenthProduct.setProductId(113);
		thirteenthProduct.setProductName("Track Pants");
		thirteenthProduct.setBrand("Adidas");
		thirteenthProduct.setCategory("Sports Wear");
		thirteenthProduct.setPrice(1699);
		thirteenthProduct.setSize("XL");
		thirteenthProduct.setColor("Navy Blue");
		boolean productThirteen = myntra.addProduct(thirteenthProduct);
		System.out.println(productThirteen);

		Product fourteenthProduct = new Product();
		fourteenthProduct.setProductId(114);
		fourteenthProduct.setProductName("Sunglasses");
		fourteenthProduct.setBrand("RayBan");
		fourteenthProduct.setCategory("Accessories");
		fourteenthProduct.setPrice(4599);
		fourteenthProduct.setSize("Free");
		fourteenthProduct.setColor("Black");
		boolean productFourteen = myntra.addProduct(fourteenthProduct);
		System.out.println(productFourteen);

		Product fifteenthProduct = new Product();
		fifteenthProduct.setProductId(115);
		fifteenthProduct.setProductName("Kids Hoodie");
		fifteenthProduct.setBrand("YK");
		fifteenthProduct.setCategory("Kids Wear");
		fifteenthProduct.setPrice(999);
		fifteenthProduct.setSize("28");
		fifteenthProduct.setColor("Yellow");
		boolean productFifteen = myntra.addProduct(fifteenthProduct);
		System.out.println(productFifteen);

		Product sixteenthProduct = new Product();
		sixteenthProduct.setProductId(116);
		sixteenthProduct.setProductName("Ethnic Saree");
		sixteenthProduct.setBrand("Mitera");
		sixteenthProduct.setCategory("Women Wear");
		sixteenthProduct.setPrice(2499);
		sixteenthProduct.setSize("Free");
		sixteenthProduct.setColor("Green");
		boolean productSixteen = myntra.addProduct(sixteenthProduct);
		System.out.println(productSixteen);

		Product seventeenthProduct = new Product();
		seventeenthProduct.setProductId(117);
		seventeenthProduct.setProductName("Backpack");
		seventeenthProduct.setBrand("Skybags");
		seventeenthProduct.setCategory("Bags");
		seventeenthProduct.setPrice(1399);
		seventeenthProduct.setSize("Large");
		seventeenthProduct.setColor("Blue");
		boolean productSeventeen = myntra.addProduct(seventeenthProduct);
		System.out.println(productSeventeen);

		Product eighteenthProduct = new Product();
		eighteenthProduct.setProductId(118);
		eighteenthProduct.setProductName("Perfume");
		eighteenthProduct.setBrand("Bella Vita");
		eighteenthProduct.setCategory("Beauty");
		eighteenthProduct.setPrice(899);
		eighteenthProduct.setSize("100ml");
		eighteenthProduct.setColor("Gold");
		boolean productEighteen = myntra.addProduct(eighteenthProduct);
		System.out.println(productEighteen);

		Product nineteenthProduct = new Product();
		nineteenthProduct.setProductId(119);
		nineteenthProduct.setProductName("Denim Jacket");
		nineteenthProduct.setBrand("Pepe Jeans");
		nineteenthProduct.setCategory("Men Wear");
		nineteenthProduct.setPrice(2799);
		nineteenthProduct.setSize("L");
		nineteenthProduct.setColor("Blue");
		boolean productNineteen = myntra.addProduct(nineteenthProduct);
		System.out.println(productNineteen);

		myntra.getProductDetails();
	
		System.out.println("----Main Ended----");
	 }
}