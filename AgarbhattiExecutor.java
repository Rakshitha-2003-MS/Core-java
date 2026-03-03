class AgarbhattiExecutor {

    public static void main(String[] divinity) {

        Agarbhatti agarbhatti = new Agarbhatti();
		
		agarbhatti.agarbhattiId = 301;
        int agarbhattiId = agarbhatti.agarbhattiId;

        agarbhatti.brand = "Cycle";
        String brand = agarbhatti.brand;

        agarbhatti.fragrance = "Sandalwood";
        String fragrance = agarbhatti.fragrance;

        agarbhatti.quantity = 20;
        int quantity = agarbhatti.quantity;

        agarbhatti.price = 45.00;
        double price = agarbhatti.price;

        agarbhatti.manufacturer = "NR Group";
        String manufacturer = agarbhatti.manufacturer;

        agarbhatti.isHandMade = true;
        boolean isHandMade = agarbhatti.isHandMade;

        agarbhatti.isEcoFriendly = true;
        boolean isEcoFriendly = agarbhatti.isEcoFriendly;
		
		System.out.println("The agarbhatti id is: " + agarbhattiId);
        System.out.println("The brand is: " + brand);
        System.out.println("The fragrance is: " + fragrance);
        System.out.println("The quantity is: " + quantity);
        System.out.println("The price is: " + price);
        System.out.println("The manufacturer is: " + manufacturer);
        System.out.println("Is handmade: " + isHandMade);
        System.out.println("Is eco friendly: " + isEcoFriendly);

    }
}