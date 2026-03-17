class Wire {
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

    public Wire() {
        this(3, "Copper Wire", 45.0, "Electrical", "Polycab", 200.0, "Red", "N/A", false, "Wiring", "Coil", "India", 200, 4.8, true, "Copper", "None", "W456", "LIC789", "Electrical");
        System.out.println("Default Constructor - Wire");
    }

    public Wire(int id, String name, double price, String type, String manufacturer,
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
    
    public void displayWireDetails() {
        System.out.println("The Wire id is: " + this.id);
        System.out.println("The Wire name is: " + this.name);
        System.out.println("The Wire price is: " + this.price);
        System.out.println("The Wire type is: " + this.type);
        System.out.println("The Wire manufacturer is: " + this.manufacturer);
        System.out.println("The Wire weight is: " + this.weight);
        System.out.println("The Wire color is: " + this.color);
        System.out.println("The Wire expiry date is: " + this.expiryDate);
        System.out.println("The Wire herbal status is: " + this.isHerbal);
        System.out.println("The Wire usage is: " + this.usage);
        System.out.println("The Wire packaging is: " + this.packaging);
        System.out.println("The Wire country is: " + this.country);
        System.out.println("The Wire stock is: " + this.stock);
        System.out.println("The Wire rating is: " + this.rating);
        System.out.println("The Wire availability is: " + this.isAvailable);
        System.out.println("The Wire ingredients are: " + this.ingredients);
        System.out.println("The Wire smell is: " + this.smell);
        System.out.println("The Wire batch number is: " + this.batchNo);
        System.out.println("The Wire license number is: " + this.licenseNo);
        System.out.println("The Wire category is: " + this.category);
        System.out.println("--------------------------------------");
    }
}
