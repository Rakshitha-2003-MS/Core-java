class TheoBroma {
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

    public TheoBroma() {
		System.out.println("Default Constructor - TheoBroma");
    }

    public TheoBroma(int id, String name, double price, String type, String manufacturer,
                    double weight, String color, String expiryDate, boolean isHerbal,
                    String usage, String packaging, String country, int stock,
                    double rating, boolean isAvailable, String ingredients,
                    String smell, String batchNo, String licenseNo, String category) {
					
		this();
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
    
    public void displayBakeryDetails() {
        System.out.println("The TheoBroma id is: " + this.id);
        System.out.println("The TheoBroma name is: " + this.name);
        System.out.println("The TheoBroma price is: " + this.price);
        System.out.println("The TheoBroma type is: " + this.type);
        System.out.println("The TheoBroma manufacturer is: " + this.manufacturer);
        System.out.println("The TheoBroma weight is: " + this.weight);
        System.out.println("The TheoBroma color is: " + this.color);
        System.out.println("The TheoBroma expiry date is: " + this.expiryDate);
        System.out.println("The TheoBroma herbal status is: " + this.isHerbal);
        System.out.println("The TheoBroma usage is: " + this.usage);
        System.out.println("The TheoBroma packaging is: " + this.packaging);
        System.out.println("The TheoBroma country is: " + this.country);
        System.out.println("The TheoBroma stock is: " + this.stock);
        System.out.println("The TheoBroma rating is: " + this.rating);
        System.out.println("The TheoBroma availability is: " + this.isAvailable);
        System.out.println("The TheoBroma ingredients are: " + this.ingredients);
        System.out.println("The TheoBroma smell is: " + this.smell);
        System.out.println("The TheoBroma batch number is: " + this.batchNo);
        System.out.println("The TheoBroma license number is: " + this.licenseNo);
        System.out.println("The TheoBroma category is: " + this.category);
        System.out.println("--------------------------------------");
    }
}
