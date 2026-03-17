class BedSheet {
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

    public BedSheet() {
        this(8, "Cotton Bed Sheet", 1200.0, "Bedding", "Bombay Dyeing", 1500.0, "White", "N/A", false, "Sleeping", "Roll", "India", 80, 4.6, true, "Cotton", "Fresh", "BS123", "LIC234", "Home Textiles");
        System.out.println("Default Constructor - BedSheet");
    }

    public BedSheet(int id, String name, double price, String type, String manufacturer,
                   double weight, String color, String expiryDate, boolean isHerbal,
                   String usage, String packaging, String country, int stock,
                   double rating, boolean isAvailable, String ingredients,
                   String smell, String batchNo, String licenseNo, String category) {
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
    
    public void displayBedSheetDetails() {
        System.out.println("The BedSheet id is: " + this.id);
        System.out.println("The BedSheet name is: " + this.name);
        System.out.println("The BedSheet price is: " + this.price);
        System.out.println("The BedSheet type is: " + this.type);
        System.out.println("The BedSheet manufacturer is: " + this.manufacturer);
        System.out.println("The BedSheet weight is: " + this.weight);
        System.out.println("The BedSheet color is: " + this.color);
        System.out.println("The BedSheet expiry date is: " + this.expiryDate);
        System.out.println("The BedSheet herbal status is: " + this.isHerbal);
        System.out.println("The BedSheet usage is: " + this.usage);
        System.out.println("The BedSheet packaging is: " + this.packaging);
        System.out.println("The BedSheet country is: " + this.country);
        System.out.println("The BedSheet stock is: " + this.stock);
        System.out.println("The BedSheet rating is: " + this.rating);
        System.out.println("The BedSheet availability is: " + this.isAvailable);
        System.out.println("The BedSheet ingredients are: " + this.ingredients);
        System.out.println("The BedSheet smell is: " + this.smell);
        System.out.println("The BedSheet batch number is: " + this.batchNo);
        System.out.println("The BedSheet license number is: " + this.licenseNo);
		System.out.println("The BedSheet category is: " + this.category);
		System.out.println("--------------------------------------");
	}
}
