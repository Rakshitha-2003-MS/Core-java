class Blanket {

    String brand;
    String color;
    String material;
    double price;
    double weight;
    boolean warm;

    Blanket() {
		System.out.println("Default constructor invoked");
	}

    Blanket(String brand,String color,String material,double price,double weight,boolean warm){
        this.brand = brand;
        this.color = color;
        this.material = material;
        this.price = price;
        this.weight = weight;
        this.warm = warm;
    }
}