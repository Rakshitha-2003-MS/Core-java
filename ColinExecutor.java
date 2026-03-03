class ColinExecutor {

    public static void main(String[] clean) {
		
        Colin colin = new Colin();
		
		colin.ItemId = 801;
        int itemId = colin.ItemId;

        colin.brandName = "Colin Glass Cleaner";
        String brandName = colin.brandName;

        colin.price = 95.00;
        double price = colin.price;

        colin.quantityInMl = 500;
        int quantity = colin.quantityInMl;

        colin.fragrance = "Fresh";
        String fragrance = colin.fragrance;

        colin.isAvailable = true;
        boolean isAvailable = colin.isAvailable;

        colin.rating = 4;
        int rating = colin.rating;
		
		System.out.println("The item id is: " + itemId);
        System.out.println("The brand name is: " + brandName);
        System.out.println("The price is: " + price);
        System.out.println("The quantity in ml is: " + quantity);
        System.out.println("The fragrance is: " + fragrance);
        System.out.println("Is available: " + isAvailable);
        System.out.println("The rating is: " + rating);
		
		

    }
}