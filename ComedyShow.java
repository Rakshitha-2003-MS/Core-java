class ComedyShow {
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

    public ComedyShow() {
        this(10, "Zakir Khan Live", 999.0, "Entertainment", "BookMyShow", 0.0, "N/A", "12-2026", false, "Entertainment", "Digital Ticket", "India", 500, 4.9, true, "Live Performance", "N/A", "CS789", "LIC890", "Events");
        System.out.println("Default Constructor - ComedyShow");
    }

    public ComedyShow(int id, String name, double price, String type, String manufacturer,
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
    
    public void displayComedyShowDetails() {
        System.out.println("The ComedyShow id is: " + this.id);
        System.out.println("The ComedyShow name is: " + this.name);
        System.out.println("The ComedyShow price is: " + this.price);
        System.out.println("The ComedyShow type is: " + this.type);
        System.out.println("The ComedyShow manufacturer is: " + this.manufacturer);
        System.out.println("The ComedyShow weight is: " + this.weight);
        System.out.println("The ComedyShow color is: " + this.color);
        System.out.println("The ComedyShow expiry date is: " + this.expiryDate);
        System.out.println("The ComedyShow herbal status is: " + this.isHerbal);
        System.out.println("The ComedyShow usage is: " + this.usage);
        System.out.println("The ComedyShow packaging is: " + this.packaging);
        System.out.println("The ComedyShow country is: " + this.country);
        System.out.println("The ComedyShow stock is: " + this.stock);
        System.out.println("The ComedyShow rating is: " + this.rating);
        System.out.println("The ComedyShow availability is: " + this.isAvailable);
        System.out.println("The ComedyShow ingredients are: " + this.ingredients);
        System.out.println("The ComedyShow smell is: " + this.smell);
        System.out.println("The ComedyShow batch number is: " + this.batchNo);
        System.out.println("The ComedyShow license number is: " + this.licenseNo);
        System.out.println("The ComedyShow category is: " + this.category);
        System.out.println("--------------------------------------");
    }
}
