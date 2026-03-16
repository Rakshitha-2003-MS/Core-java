class HotelExecutor{
    public static void main(String[] hotels){
		
		Floor floor = new Floor(1);
		
	   Hotel hotel = new Hotel(1,"Nagarjuna","Marathalli","Manju",floor);
	   
	   hotel.getHotelDetails();
	
	}
}