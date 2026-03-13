class Racket {

    String brand;
    String sport;
    double weight;
    String color;
    double price;
    String grip;
    int length;
    int width;
    boolean professional;
    String material;

    Racket() {
		System.out.println("Default constructor invoked");
	}

    Racket(String brand,String sport,double weight,String color,double price,
    String grip,int length,int width,boolean professional,String material){

        this.brand = brand;
        this.sport = sport;
        this.weight = weight;
        this.color = color;
        this.price = price;
        this.grip = grip;
        this.length = length;
        this.width = width;
        this.professional = professional;
        this.material = material;
    }
}