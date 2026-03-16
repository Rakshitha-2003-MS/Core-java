class Paper{

String type;
String color;
String size;
String brand;
String texture;
String finish;
String quality;
String use;
String packaging;
String manufacturer;
int price;
int thickness;
int weight;
int sheets;
int stock;
int rating;
int durability;
int code;
int batchNo;
int warranty;

public Paper(String type,String color,String size,String brand,String texture,
String finish,String quality,String use,String packaging,String manufacturer,
int price,int thickness,int weight,int sheets,int stock,
int rating,int durability,int code,int batchNo,int warranty){

this.type=type;
this.color=color;
this.size=size;
this.brand=brand;
this.texture=texture;
this.finish=finish;
this.quality=quality;
this.use=use;
this.packaging=packaging;
this.manufacturer=manufacturer;
this.price=price;
this.thickness=thickness;
this.weight=weight;
this.sheets=sheets;
this.stock=stock;
this.rating=rating;
this.durability=durability;
this.code=code;
this.batchNo=batchNo;
this.warranty=warranty;

}

void getPaperDetails(){

System.out.println("Type:"+type);
System.out.println("Color:"+color);
System.out.println("Size:"+size);
System.out.println("Brand:"+brand);
System.out.println("Texture:"+texture);
System.out.println("Finish:"+finish);
System.out.println("Quality:"+quality);
System.out.println("Use:"+use);
System.out.println("Packaging:"+packaging);
System.out.println("Manufacturer:"+manufacturer);
System.out.println("Price:"+price);
System.out.println("Thickness:"+thickness);
System.out.println("Weight:"+weight);
System.out.println("Sheets:"+sheets);
System.out.println("Stock:"+stock);
System.out.println("Rating:"+rating);
System.out.println("Durability:"+durability);
System.out.println("Code:"+code);
System.out.println("Batch:"+batchNo);
System.out.println("Warranty:"+warranty);

}
}