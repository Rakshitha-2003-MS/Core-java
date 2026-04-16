class Product{

	private int pId;
	private String pName;
	private String brand;
	private String category;
	private double price;
	private String size;
	private String color;
	
	public Product(){
		
	}
	
	public void setProductId(int pId){
		this.pId = pId;
	}
	public int getProductId(){
		return this.pId;
	}
	
	public void setProductName(String pName){
		this.pName = pName;
	}
	public String getProductName(){
		return this.pName;
	}
	
	public void setBrand(String brand){
		this.brand = brand;
	}
	public String getBrand(){
		return this.brand;
	}
	
	public void setCategory(String category){
		this.category = category;
	}
	public String getCategory(){
		return this.category;
	}
	
	public void setPrice(double price){
		this.price = price;
	}
	public double getPrice(){
		return this.price;
	}
	
	public void setSize(String size){
		this.size = size;
	}
	public String getSize(){
		return this.size;
	}
	
	public void setColor(String color){
		this.color = color;
	}
	public String getColor(){
		return this.color;
	}
}