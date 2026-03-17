class PaperCups {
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

    public PaperCups() {
        this(9, "Eco Paper Cups", 200.0, "Disposable", "EcoGreen", 500.0, "White", "N/A", false, "Drinking", "Pack of 100", "India", 300, 4.2, true, "Paper Pulp", "None", "PC456", "LIC567", "Disposables");
        System.out.println("Default Constructor - PaperCups");
    }

    public PaperCups(int id, String name, double price, String type, String manufacturer,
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
    
    public void displayPaperCupsDetails() {
        System.out.println("The PaperCups id is: " + this.id);
        System.out.println("The PaperCups name is: " + this.name);
        System.out.println("The PaperCups price is: " + this.price);
        System.out.println("The PaperCups type is: " + this.type);
        System.out.println("The PaperCups manufacturer is: " + this.manufacturer);
        System.out.println("The PaperCups weight is: " + this.weight);
        System.out.println("The PaperCups color is: " + this.color);
        System.out.println("The PaperCups expiry date is: " + this.expiryDate);
        System.out.println("The PaperCups herbal status is: " + this.isHerbal);
        System.out.println("The PaperCups usage is: " + this.usage);
        System.out.println("The PaperCups packaging is: " + this.packaging);
        System.out.println("The PaperCups country is: " + this.country);
        System.out.println("The PaperCups stock is: " + this.stock);
        System.out.println("The PaperCups rating is: " + this.rating);
        System.out.println("The PaperCups availability is: " + this.isAvailable);
        System.out.println("The PaperCups ingredients are: " + this.ingredients);
        System.out.println("The PaperCups smell is: " + this.smell);
        System.out.println("The PaperCups batch number is: " + this.batchNo);
        System.out.println("The PaperCups license number is: " + this.licenseNo);
        System.out.println("The PaperCups category is: " + this.category);
        System.out.println("--------------------------------------");
    }
}
