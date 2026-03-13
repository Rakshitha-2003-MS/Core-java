class Necklace {

    String brand;
    String material;
    String color;
    double price;
    double weight;
    String length;
    String type;
    String pendantType;
    boolean adjustable;
    boolean waterproof;
    boolean handmade;
    String stoneType;
    int stoneCount;
    String claspType;
    String originCountry;
    boolean limitedEdition;
    int warrantyYears;
    String finish;
    String collectionName;
    boolean unisex;

    Necklace() {
		System.out.println("Default constructor invoked");
	}

    Necklace(String brand, String material, String color, double price, double weight,
             String length, String type, String pendantType, boolean adjustable,
             boolean waterproof, boolean handmade, String stoneType, int stoneCount,
             String claspType, String originCountry, boolean limitedEdition,
             int warrantyYears, String finish, String collectionName, boolean unisex) {

        this.brand = brand;
        this.material = material;
        this.color = color;
        this.price = price;
        this.weight = weight;
        this.length = length;
        this.type = type;
        this.pendantType = pendantType;
        this.adjustable = adjustable;
        this.waterproof = waterproof;
        this.handmade = handmade;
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