class Cylinder {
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

    public Cylinder() {
        this(6, "Steel Cylinder", 850.0, "Storage", "Tata Steel", 1500.0, "Silver", "N/A", false, "Liquid Storage", "Box", "India", 25, 4.7, true, "Steel", "Metallic", "CY567", "LIC678", "Industrial");
        System.out.println("Default Constructor - Cylinder");
    }

    public Cylinder(int id, String name, double price, String type, String manufacturer,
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
    
    public void displayCylinderDetails() {
        System.out.println("The Cylinder id is: " + this.id);
        System.out.println("The Cylinder name is: " + this.name);
        System.out.println("The Cylinder price is: " + this.price);
        System.out.println("The Cylinder type is: " + this.type);
        System.out.println("The Cylinder manufacturer is: " + this.manufacturer);
        System.out.println("The Cylinder weight is: " + this.weight);
        System.out.println("The Cylinder color is: " + this.color);
        System.out.println("The Cylinder expiry date is: " + this.expiryDate);
        System.out.println("The Cylinder herbal status is: " + this.isHerbal);
        System.out.println("The Cylinder usage is: " + this.usage);
        System.out.println("The Cylinder packaging is: " + this.packaging);
        System.out.println("The Cylinder country is: " + this.country);
        System.out.println("The Cylinder stock is: " + this.stock);
        System.out.println("The Cylinder rating is: " + this.rating);
        System.out.println("The Cylinder availability is: " + this.isAvailable);
        System.out.println("The Cylinder ingredients are: " + this.ingredients);
        System.out.println("The Cylinder smell is: " + this.smell);
        System.out.println("The Cylinder batch number is: " + this.batchNo);
        System.out.println("The Cylinder license number is: " + this.licenseNo);
        System.out.println("The Cylinder category is: " + this.category);
        System.out.println("--------------------------------------");
    }
}
