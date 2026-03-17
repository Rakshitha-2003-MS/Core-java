class ZanduBalm {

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

    // Default Constructor
    public ZanduBalm() {
	
		this(1, "Zandu Balm", 120.5, "Pain Relief", "Emami", 50.0, "Green", "12-2026", true, "Headache", "Bottle", "India", 
			100, 4.5, true, "Herbs", "Strong", "B123", "LIC123", "Ayurvedic");
        System.out.println("Default Constructor - ZanduBalm");
    }

    // Parameterized Constructor
    public ZanduBalm(int id, String name, double price, String type, String manufacturer,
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
	
	public void displayBalmDetails() {
        System.out.println("The ZanduBalm id is: " + this.id);
        System.out.println("The ZanduBalm name is: " + this.name);
        System.out.println("The ZanduBalm price is: " + this.price);
        System.out.println("The ZanduBalm type is: " + this.type);
        System.out.println("The ZanduBalm manufacturer is: " + this.manufacturer);
        System.out.println("The ZanduBalm weight is: " + this.weight);
        System.out.println("The ZanduBalm color is: " + this.color);
        System.out.println("The ZanduBalm expiry date is: " + this.expiryDate);
        System.out.println("The ZanduBalm herbal status is: " + this.isHerbal);
        System.out.println("The ZanduBalm usage is: " + this.usage);
        System.out.println("The ZanduBalm packaging is: " + this.packaging);
        System.out.println("The ZanduBalm country is: " + this.country);
        System.out.println("The ZanduBalm stock is: " + this.stock);
        System.out.println("The ZanduBalm rating is: " + this.rating);
        System.out.println("The ZanduBalm availability is: " + this.isAvailable);
        System.out.println("The ZanduBalm ingredients are: " + this.ingredients);
        System.out.println("The ZanduBalm smell is: " + this.smell);
        System.out.println("The ZanduBalm batch number is: " + this.batchNo);
        System.out.println("The ZanduBalm license number is: " + this.licenseNo);
        System.out.println("The ZanduBalm category is: " + this.category);
        System.out.println("--------------------------------------\n");
    }
}