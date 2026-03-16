class Organizer{

String brand;
String material;
String color;
String type;
String usage;
String design;
String style;
String origin;
String category;
String shape;
int price;
int weight;
int size;
int stock;
int rating;
int code;
int batch;
int year;
int warranty;
int quantity;

public Organizer(String brand,String material,String color,String type,String usage,
String design,String style,String origin,String category,String shape,
int price,int weight,int size,int stock,int rating,
int code,int batch,int year,int warranty,int quantity){

this.brand=brand;
this.material=material;
this.color=color;
this.type=type;
this.usage=usage;
this.design=design;
this.style=style;
this.origin=origin;
this.category=category;
this.shape=shape;
this.price=price;
this.weight=weight;
this.size=size;
this.stock=stock;
this.rating=rating;
this.code=code;
this.batch=batch;
this.year=year;
this.warranty=warranty;
this.quantity=quantity;

}

void getOrganizerDetails(){

System.out.println("Brand:"+brand);
System.out.println("Material:"+material);
System.out.println("Color:"+color);
System.out.println("Type:"+type);
System.out.println("Usage:"+usage);
System.out.println("Design:"+design);
System.out.println("Style:"+style);
System.out.println("Origin:"+origin);
System.out.println("Category:"+category);
System.out.println("Shape:"+shape);
System.out.println("Price:"+price);
System.out.println("Weight:"+weight);
System.out.println("Size:"+size);
System.out.println("Stock:"+stock);
System.out.println("Rating:"+rating);
System.out.println("Code:"+code);
System.out.println("Batch:"+batch);
System.out.println("Year:"+year);
System.out.println("Warranty:"+warranty);
System.out.println("Quantity:"+quantity);

}
}