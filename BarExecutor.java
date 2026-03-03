class BarExecutor {

    public static void main(String[] drink) {

        Bar bar = new Bar();
		bar.orderId = 9001;
        int orderId = bar.orderId;

        bar.barName = "Sky Lounge";
        String barName = bar.barName;

        bar.location = "Bangalore";
        String location = bar.location;

        bar.brand = "Kingfisher";
        String brand = bar.brand;

        bar.entryFee = 1500.00;
        double entryFee = bar.entryFee;

        bar.drinkPrice = 350.00;
        double drinkPrice = bar.drinkPrice;

        bar.isOpen = true;
        boolean isOpen = bar.isOpen;

        bar.rating = 4;
        int rating = bar.rating;
		
		System.out.println("The order id is: " + orderId);
        System.out.println("The bar name is: " + barName);
        System.out.println("The location is: " + location);
        System.out.println("The brand is: " + brand);
        System.out.println("The entry fee is: " + entryFee);
        System.out.println("The drink price is: " + drinkPrice);
        System.out.println("Is bar open: " + isOpen);
        System.out.println("The rating is: " + rating);

    }
}