class SavanaVehicle{

	private int vehicleId;
	private String model;
	private String engine;
	private String transmission;
	private String seating;
	private double price;
	private String driveType;
	private String fuelType;
	
	public SavanaVehicle(){
		
	}
	
	public void setVehicleId(int vehicleId){
		this.vehicleId = vehicleId;
	}
	public int getVehicleId(){
		return this.vehicleId;
	}
	
	public void setModel(String model){
		this.model = model;
	}
	public String getModel(){
		return this.model;
	}
	
	public void setEngine(String engine){
		this.engine = engine;
	}
	public String getEngine(){
		return this.engine;
	}
	
	public void setTransmission(String transmission){
		this.transmission = transmission;
	}
	public String getTransmission(){
		return this.transmission;
	}
	
	public void setSeating(String seating){
		this.seating = seating;
	}
	public String getSeating(){
		return this.seating;
	}
	
	public void setPrice(double price){
		this.price = price;
	}
	public double getPrice(){
		return this.price;
	}
	
	public void setDriveType(String driveType){
		this.driveType = driveType;
	}
	public String getDriveType(){
		return this.driveType;
	}
	
	public void setFuelType(String fuelType){
		this.fuelType = fuelType;
	}
	public String getFuelType(){
		return this.fuelType;
	}
}