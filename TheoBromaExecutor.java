class TheoBromaExecutor {
    public static void main(String[] bakery) {
	
        TheoBroma theoBroma = new TheoBroma(13, "TheoBroma Cake", 299.0, "Bakery", "TheoBroma", 400.0, "Brown", "05-2026", false, "Dessert", "Box", "India", 60, 4.7, true, "Chocolate Flour", "Chocolate", "TB678", "LIC789", "Bakery");
        System.out.println("Default Constructor - TheoBroma");
		
        theoBroma.displayBakeryDetails();
    }
}
