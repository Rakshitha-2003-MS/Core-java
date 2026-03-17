class SoapHolder {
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

    public SoapHolder() {
        this(4, "Chrome Soap Holder", 150.0, "Bathroom", "Hindware", 300.0, "Silver", "N/A", false, "Soap Storage", "Box", "India", 75, 4.3, true, "Stainless Steel", "None", "SH789", "LIC012", "Bathroom");
        System.out.println("Default Constructor - SoapHolder");
    }

    public SoapHolder(int id, String name, double price, String type, String manufacturer,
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
    
    public void displaySoapHolderDetails() {
        System.out.println("The SoapHolder id is: " + this.id);
        System.out.println("The SoapHolder name is: " + this.name);
        System.out.println("The SoapHolder price is: " + this.price);
        System.out.println("The SoapHolder type is: " + this.type);
        System.out.println("The SoapHolder manufacturer is: " + this.manufacturer);
        System.out.println("The SoapHolder weight is: " + this.weight);
        System.out.println("The SoapHolder color is: " + this.color);
        System.out.println("The SoapHolder expiry date is: " + this.expiryDate);
        System.out.println("The SoapHolder herbal status is: " + this.isHerbal);
        System.out.println("The SoapHolder usage is: " + this.usage);
        System.out.println("The SoapHolder packaging is: " + this.packaging);
        System.out.println("The SoapHolder country is: " + this.country);
        System.out.println("The SoapHolder stock is: " + this.stock);
        System.out.println("The SoapHolder rating is: " + this.rating);
        System.out.println("The SoapHolder availability is: " + this.isAvailable);
        System.out.println("The SoapHolder ingredients are: " + this.ingredients);
        System.out.println("The SoapHolder smell is: " + this.smell);
        System.out.println("The SoapHolder batch number is: " + this.batchNo);
        System.out.println("The SoapHolder license number is: " + this.licenseNo);
        System.out.println("The SoapHolder category is: " + this.category);
        System.out.println("--------------------------------------");
    }
}
