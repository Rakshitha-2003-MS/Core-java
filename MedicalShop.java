class MedicalShop {
    int id;
    String name;
    double price;
    String type;
    String manufacturer;
    double weight;
    String color;
    String expiryDate;
    boolean isHerbal;
    String usage;
    String packaging;
    String country;
    int stock;
    double rating;
    boolean isAvailable;
    String ingredients;
    String smell;
    String batchNo;
    String licenseNo;
    String category;

    public MedicalShop() {
  
        System.out.println("Default Constructor - MedicalShop");
    }

    public MedicalShop(int id, String name, double price, String type, String manufacturer,
                      double weight, String color, String expiryDate, boolean isHerbal,
                      String usage, String packaging, String country, int stock,
                      double rating, boolean isAvailable, String ingredients,
                      String smell, String batchNo, String licenseNo, String category) {
					  
		this();
        this.id = id;
        this.name = name;
        this.price = price;
        this.type = type;
        this.manufacturer = manufacturer;
        this.weight = weight;
        this.color = color;
        this.expiryDate = expiryDate;
        this.isHerbal = isHerbal;
        this.usage = usage;
        this.packaging = packaging;
        this.country = country;
        this.stock = stock;
        this.rating = rating;
        this.isAvailable = isAvailable;
        this.ingredients = ingredients;
        this.smell = smell;
        this.batchNo = batchNo;
        this.licenseNo = licenseNo;
        this.category = category;
    }
    
    public void displayMedicalShopDetails() {
        System.out.println("The MedicalShop id is: " + this.id);
        System.out.println("The MedicalShop name is: " + this.name);
        System.out.println("The MedicalShop price is: " + this.price);
        System.out.println("The MedicalShop type is: " + this.type);
        System.out.println("The MedicalShop manufacturer is: " + this.manufacturer);
        System.out.println("The MedicalShop weight is: " + this.weight);
        System.out.println("The MedicalShop color is: " + this.color);
        System.out.println("The MedicalShop expiry date is: " + this.expiryDate);
        System.out.println("The MedicalShop herbal status is: " + this.isHerbal);
        System.out.println("The MedicalShop usage is: " + this.usage);
        System.out.println("The MedicalShop packaging is: " + this.packaging);
        System.out.println("The MedicalShop country is: " + this.country);
        System.out.println("The MedicalShop stock is: " + this.stock);
        System.out.println("The MedicalShop rating is: " + this.rating);
        System.out.println("The MedicalShop availability is: " + this.isAvailable);
        System.out.println("The MedicalShop ingredients are: " + this.ingredients);
        System.out.println("The MedicalShop smell is: " + this.smell);
        System.out.println("The MedicalShop batch number is: " + this.batchNo);
        System.out.println("The MedicalShop license number is: " + this.licenseNo);
        System.out.println("The MedicalShop category is: " + this.category);
        System.out.println("--------------------------------------");
    }
}
