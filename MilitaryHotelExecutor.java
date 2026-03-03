class MilitaryHotelExecutor {

    public static void main(String[] hotel) {

        // Object Creation
        MilitaryHotel militaryHotel = new MilitaryHotel();
		
        militaryHotel.hotelName = "Nagarjuna Military Hotel";
        String hotelName = militaryHotel.hotelName;

        militaryHotel.location = "Bangalore";
        String location = militaryHotel.location;

        militaryHotel.isNonVegAvailable = true;
        boolean isNonVegAvailable = militaryHotel.isNonVegAvailable;

        militaryHotel.averagePrice = 350.00;
        double averagePrice = militaryHotel.averagePrice;

        militaryHotel.rating = 5;
        int rating = militaryHotel.rating;


        System.out.println("----- Military Hotel Details -----");
		System.out.println("The hotel name is: " + hotelName);
        System.out.println("The location is: " + location);
        System.out.println("Is non-veg available: " + isNonVegAvailable);
        System.out.println("The average price is: " + averagePrice);
        System.out.println("The rating is: " + rating + "stars");
		System.out.println("----------------------------------");
    }
}