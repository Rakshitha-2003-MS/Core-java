class HMRunner{
     
	public static void main(String[] args){
	    System.out.println("----Main Started----");
		 
		HM hm = new HM();
		 
		ProductItem firstItem = new ProductItem();
		firstItem.setItemId(1001);
		firstItem.setItemName("Slim Fit Jeans");
		firstItem.setCategory("Men");
		firstItem.setSize("32");
		firstItem.setColor("Blue");
		firstItem.setPrice(599.0);
		firstItem.setMaterial("Cotton");
		firstItem.setCollection("Basics");
		boolean firstAdded = hm.addProductItem(firstItem);
		System.out.println(firstAdded);

		ProductItem secondItem = new ProductItem();
		secondItem.setItemId(1002);
		secondItem.setItemName("Floral Dress");
		secondItem.setCategory("Women");
		secondItem.setSize("M");
		secondItem.setColor("Pink");
		secondItem.setPrice(1299.0);
		secondItem.setMaterial("Polyester");
		secondItem.setCollection("Summer");
		boolean secondAdded = hm.addProductItem(secondItem);
		System.out.println(secondAdded);

		ProductItem thirdItem = new ProductItem();
		thirdItem.setItemId(1003);
		thirdItem.setItemName("White T-Shirt");
		thirdItem.setCategory("Men");
		thirdItem.setSize("L");
		thirdItem.setColor("White");
		thirdItem.setPrice(399.0);
		thirdItem.setMaterial("Cotton");
		thirdItem.setCollection("Essentials");
		boolean thirdAdded = hm.addProductItem(thirdItem);
		System.out.println(thirdAdded);

		ProductItem fourthItem = new ProductItem();
		fourthItem.setItemId(1004);
		fourthItem.setItemName("Leather Jacket");
		fourthItem.setCategory("Men");
		fourthItem.setSize("M");
		fourthItem.setColor("Black");
		fourthItem.setPrice(2999.0);
		fourthItem.setMaterial("Faux Leather");
		fourthItem.setCollection("Streetwear");
		boolean fourthAdded = hm.addProductItem(fourthItem);
		System.out.println(fourthAdded);

		ProductItem fifthItem = new ProductItem();
		fifthItem.setItemId(1005);
		fifthItem.setItemName("Midi Skirt");
		fifthItem.setCategory("Women");
		fifthItem.setSize("S");
		fifthItem.setColor("Green");
		fifthItem.setPrice(899.0);
		fifthItem.setMaterial("Viscose");
		fifthItem.setCollection("Boho");
		boolean fifthAdded = hm.addProductItem(fifthItem);
		System.out.println(fifthAdded);

		ProductItem sixthItem = new ProductItem();
		sixthItem.setItemId(1006);
		sixthItem.setItemName("Hoodie");
		sixthItem.setCategory("Men");
		sixthItem.setSize("XL");
		sixthItem.setColor("Grey");
		sixthItem.setPrice(1499.0);
		sixthItem.setMaterial("Cotton Blend");
		sixthItem.setCollection("Sportswear");
		boolean sixthAdded = hm.addProductItem(sixthItem);
		System.out.println(sixthAdded);

		ProductItem seventhItem = new ProductItem();
		seventhItem.setItemId(1007);
		seventhItem.setItemName("Blouse");
		seventhItem.setCategory("Women");
		seventhItem.setSize("M");
		seventhItem.setColor("White");
		seventhItem.setPrice(699.0);
		seventhItem.setMaterial("Silk");
		seventhItem.setCollection("Office");
		boolean seventhAdded = hm.addProductItem(seventhItem);
		System.out.println(seventhAdded);

		ProductItem eighthItem = new ProductItem();
		eighthItem.setItemId(1008);
		eighthItem.setItemName("Cargo Pants");
		eighthItem.setCategory("Men");
		eighthItem.setSize("34");
		eighthItem.setColor("Khaki");
		eighthItem.setPrice(1299.0);
		eighthItem.setMaterial("Cotton");
		eighthItem.setCollection("Urban");
		boolean eighthAdded = hm.addProductItem(eighthItem);
		System.out.println(eighthAdded);

		ProductItem ninthItem = new ProductItem();
		ninthItem.setItemId(1009);
		ninthItem.setItemName("Sneakers");
		ninthItem.setCategory("Women");
		ninthItem.setSize("38");
		ninthItem.setColor("White");
		ninthItem.setPrice(1999.0);
		ninthItem.setMaterial("Synthetic");
		ninthItem.setCollection("Active");
		boolean ninthAdded = hm.addProductItem(ninthItem);
		System.out.println(ninthAdded);

		ProductItem tenthItem = new ProductItem();
		tenthItem.setItemId(1010);
		tenthItem.setItemName("Sweater");
		tenthItem.setCategory("Women");
		tenthItem.setSize("L");
		tenthItem.setColor("Beige");
		tenthItem.setPrice(1699.0);
		tenthItem.setMaterial("Wool Blend");
		tenthItem.setCollection("Winter");
		boolean tenthAdded = hm.addProductItem(tenthItem);
		System.out.println(tenthAdded);

		ProductItem eleventhItem = new ProductItem();
		eleventhItem.setItemId(1011);
		eleventhItem.setItemName("Chinos");
		eleventhItem.setCategory("Men");
		eleventhItem.setSize("32");
		eleventhItem.setColor("Navy");
		eleventhItem.setPrice(999.0);
		eleventhItem.setMaterial("Cotton");
		eleventhItem.setCollection("Smart Casual");
		boolean eleventhAdded = hm.addProductItem(eleventhItem);
		System.out.println(eleventhAdded);

		ProductItem twelfthItem = new ProductItem();
		twelfthItem.setItemId(1012);
		twelfthItem.setItemName("Crop Top");
		twelfthItem.setCategory("Women");
		twelfthItem.setSize("S");
		twelfthItem.setColor("Yellow");
		twelfthItem.setPrice(499.0);
		twelfthItem.setMaterial("Cotton");
		twelfthItem.setCollection("Trend");
		boolean twelfthAdded = hm.addProductItem(twelfthItem);
		System.out.println(twelfthAdded);

		ProductItem thirteenthItem = new ProductItem();
		thirteenthItem.setItemId(1013);
		thirteenthItem.setItemName("Polo Shirt");
		thirteenthItem.setCategory("Men");
		thirteenthItem.setSize("M");
		thirteenthItem.setColor("Red");
		thirteenthItem.setPrice(799.0);
		thirteenthItem.setMaterial("Pique Cotton");
		thirteenthItem.setCollection("Golf");
		boolean thirteenthAdded = hm.addProductItem(thirteenthItem);
		System.out.println(thirteenthAdded);

		ProductItem fourteenthItem = new ProductItem();
		fourteenthItem.setItemId(1014);
		fourteenthItem.setItemName("Maxi Dress");
		fourteenthItem.setCategory("Women");
		fourteenthItem.setSize("L");
		fourteenthItem.setColor("Black");
		fourteenthItem.setPrice(2199.0);
		fourteenthItem.setMaterial("Chiffon");
		fourteenthItem.setCollection("Evening");
		boolean fourteenthAdded = hm.addProductItem(fourteenthItem);
		System.out.println(fourteenthAdded);

		ProductItem fifteenthItem = new ProductItem();
		fifteenthItem.setItemId(1015);
		fifteenthItem.setItemName("Track Pants");
		fifteenthItem.setCategory("Men");
		fifteenthItem.setSize("L");
		fifteenthItem.setColor("Black");
		fifteenthItem.setPrice(899.0);
		fifteenthItem.setMaterial("Polyester");
		fifteenthItem.setCollection("Active");
		boolean fifteenthAdded = hm.addProductItem(fifteenthItem);
		System.out.println(fifteenthAdded);

		ProductItem sixteenthItem = new ProductItem();
		sixteenthItem.setItemId(1016);
		sixteenthItem.setItemName("Cardigan");
		sixteenthItem.setCategory("Women");
		sixteenthItem.setSize("M");
		sixteenthItem.setColor("Cream");
		sixteenthItem.setPrice(1399.0);
		sixteenthItem.setMaterial("Acrylic");
		sixteenthItem.setCollection("Knitwear");
		boolean sixteenthAdded = hm.addProductItem(sixteenthItem);
		System.out.println(sixteenthAdded);

		ProductItem seventeenthItem = new ProductItem();
		seventeenthItem.setItemId(1017);
		seventeenthItem.setItemName("Loafers");
		seventeenthItem.setCategory("Men");
		seventeenthItem.setSize("42");
		seventeenthItem.setColor("Brown");
		seventeenthItem.setPrice(2499.0);
		seventeenthItem.setMaterial("Leather");
		seventeenthItem.setCollection("Formal");
		boolean seventeenthAdded = hm.addProductItem(seventeenthItem);
		System.out.println(seventeenthAdded);

		ProductItem eighteenthItem = new ProductItem();
		eighteenthItem.setItemId(1018);
		eighteenthItem.setItemName("Leggings");
		eighteenthItem.setCategory("Women");
		eighteenthItem.setSize("S");
		eighteenthItem.setColor("Black");
		eighteenthItem.setPrice(599.0);
		eighteenthItem.setMaterial("Spandex");
		eighteenthItem.setCollection("Active");
		boolean eighteenthAdded = hm.addProductItem(eighteenthItem);
		System.out.println(eighteenthAdded);

		ProductItem nineteenthItem = new ProductItem();
		nineteenthItem.setItemId(1019);
		nineteenthItem.setItemName("Denim Jacket");
		nineteenthItem.setCategory("Women");
		nineteenthItem.setSize("M");
		nineteenthItem.setColor("Light Wash");
		nineteenthItem.setPrice(1899.0);
		nineteenthItem.setMaterial("Denim");
		nineteenthItem.setCollection("Casual");
		boolean nineteenthAdded = hm.addProductItem(nineteenthItem);
		System.out.println(nineteenthAdded);

		hm.getProductItems();
	
		System.out.println("----Main Ended----");
	 }
}