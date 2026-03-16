class Organ{

String name;
String function;
String system;
String color;
String shape;
String type;
String location;
String health;
String category;
String species;
int weight;
int size;
int cells;
int rating;
int code;
int batch;
int year;
int capacity;
int signals;
int count;

public Organ(String name,String function,String system,String color,String shape,
String type,String location,String health,String category,String species,
int weight,int size,int cells,int rating,int code,
int batch,int year,int capacity,int signals,int count){

this.name=name;
this.function=function;
this.system=system;
this.color=color;
this.shape=shape;
this.type=type;
this.location=location;
this.health=health;
this.category=category;
this.species=species;
this.weight=weight;
this.size=size;
this.cells=cells;
this.rating=rating;
this.code=code;
this.batch=batch;
this.year=year;
this.capacity=capacity;
this.signals=signals;
this.count=count;

}

void getOrganDetails(){

System.out.println("Name:"+name);
System.out.println("Function:"+function);
System.out.println("System:"+system);
System.out.println("Color:"+color);
System.out.println("Shape:"+shape);
System.out.println("Type:"+type);
System.out.println("Location:"+location);
System.out.println("Health:"+health);
System.out.println("Category:"+category);
System.out.println("Species:"+species);
System.out.println("Weight:"+weight);
System.out.println("Size:"+size);
System.out.println("Cells:"+cells);
System.out.println("Rating:"+rating);
System.out.println("Code:"+code);
System.out.println("Batch:"+batch);
System.out.println("Year:"+year);
System.out.println("Capacity:"+capacity);
System.out.println("Signals:"+signals);
System.out.println("Count:"+count);

}
}