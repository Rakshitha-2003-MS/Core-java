class MysoreSandalSoapExecutor {

    public static void main(String[] wash) {

        MysoreSandalSoap soap = new MysoreSandalSoap();
		
		soap.soapId = 501;
        int soapId = soap.soapId;

        soap.weightInGrams = 125;
        int weight = soap.weightInGrams;

        soap.price = 45.00;
        double price = soap.price;

        soap.fragrance = "Sandalwood";
        String fragrance = soap.fragrance;

        soap.isOriginal = true;
        boolean isOriginal = soap.isOriginal;

        soap.manufacturingDate = "01-01-2026";
        String manufacturingDate = soap.manufacturingDate;

        soap.rating = 5;
        int rating = soap.rating;

		System.out.println("The soap id is: " + soapId);
        System.out.println("The weight in grams is: " + weight);
        System.out.println("The price is: " + price);
        System.out.println("The fragrance is: " + fragrance);
        System.out.println("Is original: " + isOriginal);
        System.out.println("The manufacturing date is: " + manufacturingDate);
        System.out.println("The rating is: " + rating);
    }
}