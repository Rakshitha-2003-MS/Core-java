class SanitizerExecutor {

    public static void main(String[] hygiene) {

        Sanitizer sanitizer = new Sanitizer();
		
		sanitizer.sanitizerId = 701;
        int sanitizerId = sanitizer.sanitizerId;

        sanitizer.brand = "Dettol";
        String brand = sanitizer.brand;

        sanitizer.type = "Liquid";
        String type = sanitizer.type;

        sanitizer.quantityInMl = 500;
        int quantity = sanitizer.quantityInMl;

        sanitizer.price = 199.00;
        double price = sanitizer.price;

        sanitizer.isAlcoholBased = true;
        boolean isAlcoholBased = sanitizer.isAlcoholBased;

        sanitizer.hasMoisturizer = true;
        boolean hasMoisturizer = sanitizer.hasMoisturizer;

        sanitizer.expiryDate = "12-12-2027";
        String expiryDate = sanitizer.expiryDate;
		
		System.out.println("The sanitizer id is: " + sanitizerId);
        System.out.println("The brand is: " + brand);
        System.out.println("The type is: " + type);
        System.out.println("The quantity in ml is: " + quantity);
        System.out.println("The price is: " + price);
        System.out.println("Is alcohol based: " + isAlcoholBased);
        System.out.println("Has moisturizer: " + hasMoisturizer);
        System.out.println("Expiry date: " + expiryDate);

    }
}