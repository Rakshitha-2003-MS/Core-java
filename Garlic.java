class Garlic{

String type;
String color;
String origin;
String taste;
String quality;
String size;
String shape;
String brand;
String packaging;
String aroma;
int price;
int weight;
int quantity;
int stock;
int rating;
int shelfLife;
int harvestYear;
int code;
int batchNo;
int warranty;

public Garlic(String type,String color,String origin,String taste,String quality,
String size,String shape,String brand,String packaging,String aroma,
int price,int weight,int quantity,int stock,int rating,
int shelfLife,int harvestYear,int code,int batchNo,int warranty){

this.type=type;
this.color=color;
this.origin=origin;
this.taste=taste;
this.quality=quality;
this.size=size;
this.shape=shape;
this.brand=brand;
this.packaging=packaging;
this.aroma=aroma;
this.price=price;
this.weight=weight;
this.quantity=quantity;
this.stock=stock;
this.rating=rating;
this.shelfLife=shelfLife;
this.harvestYear=harvestYear;
this.code=code;
this.batchNo=batchNo;
this.warranty=warranty;

}

void getGarlicDetails(){

System.out.println("Type:"+type);
System.out.println("Color:"+color);
System.out.println("Origin:"+origin);
System.out.println("Taste:"+taste);
System.out.println("Quality:"+quality);
System.out.println("Size:"+size);
System.out.println("Shape:"+shape);
System.out.println("Brand:"+brand);
System.out.println("Packaging:"+packaging);
System.out.println("Aroma:"+aroma);
System.out.println("Price:"+price);
System.out.println("Weight:"+weight);
System.out.println("Quantity:"+quantity);
System.out.println("Stock:"+stock);
System.out.println("Rating:"+rating);
System.out.println("ShelfLife:"+shelfLife);
System.out.println("HarvestYear:"+harvestYear);
System.out.println("Code:"+code);
System.out.println("Batch:"+batchNo);
System.out.println("Warranty:"+warranty);

}
}