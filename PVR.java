class PVR{

String theatreName;
String city;
String screenType;
String movieName;
String language;
String format;
String foodType;
String brand;
String service;
String location;
int screens;
int seats;
int rating;
int year;
int shows;
int price;
int code;
int staff;
int bookings;
int parking;

public PVR(String theatreName,String city,String screenType,String movieName,String language,
String format,String foodType,String brand,String service,String location,
int screens,int seats,int rating,int year,int shows,
int price,int code,int staff,int bookings,int parking){

this.theatreName=theatreName;
this.city=city;
this.screenType=screenType;
this.movieName=movieName;
this.language=language;
this.format=format;
this.foodType=foodType;
this.brand=brand;
this.service=service;
this.location=location;
this.screens=screens;
this.seats=seats;
this.rating=rating;
this.year=year;
this.shows=shows;
this.price=price;
this.code=code;
this.staff=staff;
this.bookings=bookings;
this.parking=parking;
}

void getPVRDetails(){

System.out.println("Theatre:"+theatreName);
System.out.println("City:"+city);
System.out.println("ScreenType:"+screenType);
System.out.println("Movie:"+movieName);
System.out.println("Language:"+language);
System.out.println("Format:"+format);
System.out.println("Food:"+foodType);
System.out.println("Brand:"+brand);
System.out.println("Service:"+service);
System.out.println("Location:"+location);
System.out.println("Screens:"+screens);
System.out.println("Seats:"+seats);
System.out.println("Rating:"+rating);
System.out.println("Year:"+year);
System.out.println("Shows:"+shows);
System.out.println("Price:"+price);
System.out.println("Code:"+code);
System.out.println("Staff:"+staff);
System.out.println("Bookings:"+bookings);
System.out.println("Parking:"+parking);

}
}