class LionDates {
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

    public LionDates() {
        this(12, "Lion Brand Dates", 450.0, "Dry Fruit", "Lion Dates", 500.0, "Brown", "03-2027", true, "Healthy Snack", "Box", "India", 90, 4.8, true, "Dates", "Sweet", "LD345", "LIC456", "Dry Fruits");
        System.out.println("Default Constructor - LionDates");
    }

    public LionDates(int id, String name, double price, String type, String manufacturer,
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
    
    public void displayDatesDetails() {
        System.out.println("The LionDates id is: " + this.id);
        System.out.println("The LionDates name is: " + this.name);
        System.out.println("The LionDates price is: " + this.price);
        System.out.println("The LionDates type is: " + this.type);
        System.out.println("The LionDates manufacturer is: " + this.manufacturer);
        System.out.println("The LionDates weight is: " + this.weight);
        System.out.println("The LionDates color is: " + this.color);
        System.out.println("The LionDates expiry date is: " + this.expiryDate);
        System.out.println("The LionDates herbal status is: " + this.isHerbal);
        System.out.println("The LionDates usage is: " + this.usage);
        System.out.println("The LionDates packaging is: " + this.packaging);
        System.out.println("The LionDates country is: " + this.country);
        System.out.println("The LionDates stock is: " + this.stock);
        System.out.println("The LionDates rating is: " + this.rating);
        System.out.println("The LionDates availability is: " + this.isAvailable);
        System.out.println("The LionDates ingredients are: " + this.ingredients);
        System.out.println("The LionDates smell is: " + this.smell);
        System.out.println("The LionDates batch number is: " + this.batchNo);
        System.out.println("The LionDates license number is: " + this.licenseNo);
        System.out.println("The LionDates category is: " + this.category);
        System.out.println("--------------------------------------");
    }
}
