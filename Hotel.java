class Hotel{
    int hotelId;
	String hotelName;
	String hotelAddress;
	String hotelOwner;
	Floor floor;
	
	public Hotel(int hotelId, String hotelName, String hotelAddress, String hotelOwner,Floor floor){
		this.hotelId = hotelId;
		this.hotelName = hotelName;
		this.hotelAddress = hotelAddress;
		this.hotelOwner = hotelOwner;
		this.floor = floor;
	}
	
	public void getHotelDetails(){
		System.out.println("The hotel Id is "+this.hotelId);
		System.out.println("The hotel name is "+this.hotelName);
		System.out.println("The hotel address is "+this.hotelAddress);
		System.out.println("The hotel owner name is "+this.hotelOwner);
		this.floor.getFloorDetails();
	}

}