class Pepper{

String type;
String color;
String origin;
String taste;
String quality;
String grade;
String form;
String brand;
String packageType;
String aroma;
int price;
int weight;
int quantity;
int stock;
int rating;
int exportCount;
int shelfLife;
int harvestYear;
int code;
int batchNo;

public Pepper(String type,String color,String origin,String taste,String quality,
String grade,String form,String brand,String packageType,String aroma,
int price,int weight,int quantity,int stock,int rating,
int exportCount,int shelfLife,int harvestYear,int code,int batchNo){

this.type=type;
this.color=color;
this.origin=origin;
this.taste=taste;
this.quality=quality;
this.grade=grade;
this.form=form;
this.brand=brand;
this.packageType=packageType;
this.aroma=aroma;
this.price=price;
this.weight=weight;
this.quantity=quantity;
this.stock=stock;
this.rating=rating;
this.exportCount=exportCount;
this.shelfLife=shelfLife;
this.harvestYear=harvestYear;
this.code=code;
this.batchNo=batchNo;

}

void getPepperDetails(){

System.out.println("Type:"+type);
System.out.println("Color:"+color);
System.out.println("Origin:"+origin);
System.out.println("Taste:"+taste);
System.out.println("Quality:"+quality);
System.out.println("Grade:"+grade);
System.out.println("Form:"+form);
System.out.println("Brand:"+brand);
System.out.println("Package:"+packageType);
System.out.println("Aroma:"+aroma);
System.out.println("Price:"+price);
System.out.println("Weight:"+weight);
System.out.println("Quantity:"+quantity);
System.out.println("Stock:"+stock);
System.out.println("Rating:"+rating);
System.out.println("Export:"+exportCount);
System.out.println("ShelfLife:"+shelfLife);
System.out.println("HarvestYear:"+harvestYear);
System.out.println("Code:"+code);
System.out.println("Batch:"+batchNo);

}
}