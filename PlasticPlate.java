class PlasticPlate {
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

    public PlasticPlate() {
        this(11, "Disposable Plastic Plate", 300.0, "Tableware", "PackSavvy", 2000.0, "White", "N/A", false, "Serving", "Pack of 50", "India", 400, 4.0, true, "Food Grade Plastic", "None", "PP012", "LIC123", "Disposables");
        System.out.println("Default Constructor - PlasticPlate");
    }

    public PlasticPlate(int id, String name, double price, String type, String manufacturer,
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
    
        public void displayPlasticPlateDetails() {
        System.out.println("The PlasticPlate id is: " + this.id);
        System.out.println("The PlasticPlate name is: " + this.name);
        System.out.println("The PlasticPlate price is: " + this.price);
        System.out.println("The PlasticPlate type is: " + this.type);
        System.out.println("The PlasticPlate manufacturer is: " + this.manufacturer);
        System.out.println("The PlasticPlate weight is: " + this.weight);
        System.out.println("The PlasticPlate color is: " + this.color);
        System.out.println("The PlasticPlate expiry date is: " + this.expiryDate);
        System.out.println("The PlasticPlate herbal status is: " + this.isHerbal);
        System.out.println("The PlasticPlate usage is: " + this.usage);
        System.out.println("The PlasticPlate packaging is: " + this.packaging);
        System.out.println("The PlasticPlate country is: " + this.country);
        System.out.println("The PlasticPlate stock is: " + this.stock);
        System.out.println("The PlasticPlate rating is: " + this.rating);
        System.out.println("The PlasticPlate availability is: " + this.isAvailable);
        System.out.println("The PlasticPlate ingredients are: " + this.ingredients);
        System.out.println("The PlasticPlate smell is: " + this.smell);
        System.out.println("The PlasticPlate batch number is: " + this.batchNo);
        System.out.println("The PlasticPlate license number is: " + this.licenseNo);
        System.out.println("The PlasticPlate category is: " + this.category);
        System.out.println("--------------------------------------");
    }
}

