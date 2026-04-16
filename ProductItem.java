class ProductItem{

	private int itemId;
	private String itemName;
	private String category;
	private String size;
	private String color;
	private double price;
	private String material;
	private String collection;
	
	public ProductItem(){
		
	}
	
	public void setItemId(int itemId){
		this.itemId = itemId;
	}
	public int getItemId(){
		return this.itemId;
	}
	
	public void setItemName(String itemName){
		this.itemName = itemName;
	}
	public String getItemName(){
		return this.itemName;
	}
	
	public void setCategory(String category){
		this.category = category;
	}
	public String getCategory(){
		return this.category;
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
	
	public void setPrice(double price){
		this.price = price;
	}
	public double getPrice(){
		return this.price;
	}
	
	public void setMaterial(String material){
		this.material = material;
	}
	public String getMaterial(){
		return this.material;
	}
	
	public void setCollection(String collection){
		this.collection = collection;
	}
	public String getCollection(){
		return this.collection;
	}
}
