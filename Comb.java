class Comb {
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

    public Comb() {
        this(5, "Plastic Comb", 25.0, "Grooming", "Nyle", 20.0, "Black", "N/A", false, "Hair Combing", "Packet", "India", 500, 4.1, true, "Plastic", "None", "C234", "LIC345", "Personal Care");
        System.out.println("Default Constructor - Comb");
    }

    public Comb(int id, String name, double price, String type, String manufacturer,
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
    
    public void displayCombDetails() {
        System.out.println("The Comb id is: " + this.id);
        System.out.println("The Comb name is: " + this.name);
        System.out.println("The Comb price is: " + this.price);
        System.out.println("The Comb type is: " + this.type);
        System.out.println("The Comb manufacturer is: " + this.manufacturer);
        System.out.println("The Comb weight is: " + this.weight);
        System.out.println("The Comb color is: " + this.color);
        System.out.println("The Comb expiry date is: " + this.expiryDate);
        System.out.println("The Comb herbal status is: " + this.isHerbal);
        System.out.println("The Comb usage is: " + this.usage);
        System.out.println("The Comb packaging is: " + this.packaging);
        System.out.println("The Comb country is: " + this.country);
        System.out.println("The Comb stock is: " + this.stock);
        System.out.println("The Comb rating is: " + this.rating);
        System.out.println("The Comb availability is: " + this.isAvailable);
        System.out.println("The Comb ingredients are: " + this.ingredients);
        System.out.println("The Comb smell is: " + this.smell);
        System.out.println("The Comb batch number is: " + this.batchNo);
        System.out.println("The Comb license number is: " + this.licenseNo);
        System.out.println("The Comb category is: " + this.category);
        System.out.println("--------------------------------------");
    }
}
