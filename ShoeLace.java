class ShoeLace {

    String brand;
    String color;
    int length;
    String material;
    double price;
    boolean elastic;
    String type;
    String size;
    String country;
    boolean durable;

    ShoeLace() {
		System.out.println("Default constructor invoked");
	}

    ShoeLace(String brand,String color,int length,String material,double price,
    boolean elastic,String type,String size,String country,boolean durable){

        this.brand = brand;
        this.color = color;
        this.length = length;
        this.material = material;
        this.price = price;
        this.elastic = elastic;
        this.type = type;
        this.size = size;
        this.country = country;
        this.durable = durable;
    }
}