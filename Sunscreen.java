class Sunscreen {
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

    public Sunscreen() {
        this(7, "Lotus Sunscreen", 350.0, "Sun Protection", "Lotus Herbals", 50.0, "White", "06-2027", true, "UV Protection", "Tube", "India", 120, 4.4, true, "Aloe Vera SPF30", "Fresh", "SS890", "LIC901", "Skincare");
        System.out.println("Default Constructor - Sunscreen");
    }

    public Sunscreen(int id, String name, double price, String type, String manufacturer,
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
    
    public void displaySunscreenDetails() {
        System.out.println("The Sunscreen id is: " + this.id);
        System.out.println("The Sunscreen name is: " + this.name);
        System.out.println("The Sunscreen price is: " + this.price);
        System.out.println("The Sunscreen type is: " + this.type);
        System.out.println("The Sunscreen manufacturer is: " + this.manufacturer);
        System.out.println("The Sunscreen weight is: " + this.weight);
        System.out.println("The Sunscreen color is: " + this.color);
        System.out.println("The Sunscreen expiry date is: " + this.expiryDate);
        System.out.println("The Sunscreen herbal status is: " + this.isHerbal);
        System.out.println("The Sunscreen usage is: " + this.usage);
        System.out.println("The Sunscreen packaging is: " + this.packaging);
        System.out.println("The Sunscreen country is: " + this.country);
        System.out.println("The Sunscreen stock is: " + this.stock);
        System.out.println("The Sunscreen rating is: " + this.rating);
        System.out.println("The Sunscreen availability is: " + this.isAvailable);
        System.out.println("The Sunscreen ingredients are: " + this.ingredients);
        System.out.println("The Sunscreen smell is: " + this.smell);
        System.out.println("The Sunscreen batch number is: " + this.batchNo);
        System.out.println("The Sunscreen license number is: " + this.licenseNo);
        System.out.println("The Sunscreen category is: " + this.category);
        System.out.println("--------------------------------------");
    }
}
