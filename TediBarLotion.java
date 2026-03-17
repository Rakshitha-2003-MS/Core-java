class TediBarLotion {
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

    public TediBarLotion() {
        this(2, "TediBar Lotion", 89.5, "Moisturizer", "TediCare", 100.0, "White", "08-2026", true, "Dry Skin", "Tube", "India", 150, 4.2, true, "Aloe Vera", "Mild", "T123", "LIC456", "Skincare");
        System.out.println("Default Constructor - TediBarLotion\n");
    }

    public TediBarLotion(int id, String name, double price, String type, String manufacturer,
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
    
    public void displayLotionDetails() {
        System.out.println("The TediBarLotion id is: " + this.id);
        System.out.println("The TediBarLotion name is: " + this.name);
        System.out.println("The TediBarLotion price is: " + this.price);
        System.out.println("The TediBarLotion type is: " + this.type);
        System.out.println("The TediBarLotion manufacturer is: " + this.manufacturer);
        System.out.println("The TediBarLotion weight is: " + this.weight);
        System.out.println("The TediBarLotion color is: " + this.color);
        System.out.println("The TediBarLotion expiry date is: " + this.expiryDate);
        System.out.println("The TediBarLotion herbal status is: " + this.isHerbal);
        System.out.println("The TediBarLotion usage is: " + this.usage);
        System.out.println("The TediBarLotion packaging is: " + this.packaging);
        System.out.println("The TediBarLotion country is: " + this.country);
        System.out.println("The TediBarLotion stock is: " + this.stock);
        System.out.println("The TediBarLotion rating is: " + this.rating);
        System.out.println("The TediBarLotion availability is: " + this.isAvailable);
        System.out.println("The TediBarLotion ingredients are: " + this.ingredients);
        System.out.println("The TediBarLotion smell is: " + this.smell);
        System.out.println("The TediBarLotion batch number is: " + this.batchNo);
        System.out.println("The TediBarLotion license number is: " + this.licenseNo);
        System.out.println("The TediBarLotion category is: " + this.category);
        System.out.println("--------------------------------------");
    }
}
