class Bracelet {

    String brand;
    String material;
    String color;
    double price;
    double weight;
    String type;
    String size;
    boolean adjustable;
    boolean waterproof;
    boolean handmade;
    String design;
    String stoneType;
    int stoneCount;
    String claspType;
    String originCountry;
    boolean limitedEdition;
    int warrantyYears;
    String finish;
    String collectionName;
    boolean unisex;

    Bracelet() {
		System.out.println("Default constructor invoked");
	}

    Bracelet(String brand, String material, String color, double price, double weight,
             String type, String size, boolean adjustable, boolean waterproof,
             boolean handmade, String design, String stoneType, int stoneCount,
             String claspType, String originCountry, boolean limitedEdition,
             int warrantyYears, String finish, String collectionName, boolean unisex) {

        this.brand = brand;
        this.material = material;
        this.color = color;
        this.price = price;
        this.weight = weight;
        this.type = type;
        this.size = size;
        this.adjustable = adjustable;
        this.waterproof = waterproof;
        this.handmade = handmade;
        this.design = design;
        this.stoneType = stoneType;
        this.stoneCount = stoneCount;
        this.claspType = claspType;
        this.originCountry = originCountry;
        this.limitedEdition = limitedEdition;
        this.warrantyYears = warrantyYears;
        this.finish = finish;
        this.collectionName = collectionName;
        this.unisex = unisex;
    }
}