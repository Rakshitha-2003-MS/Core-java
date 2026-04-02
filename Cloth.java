class Cloth {

    private int clothId;
    private String clothName;
    private String fabricType;      
    private String color;
    private double pricePerMeter;
    private int lengthInMeters;
    private boolean isAvailable;

    public void setClothId(int clothId) {
        this.clothId = clothId;
    }

    public int getClothId() {
        return this.clothId;
    }

    public void setClothName(String clothName) {
        this.clothName = clothName;
    }

    public String getClothName() {
        return this.clothName;
    }

    public void setFabricType(String fabricType) {
        this.fabricType = fabricType;
    }

    public String getFabricType() {
        return this.fabricType;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return this.color;
    }

    public void setPricePerMeter(double pricePerMeter) {
        this.pricePerMeter = pricePerMeter;
    }

    public double getPricePerMeter() {
        return this.pricePerMeter;
    }

    public void setLengthInMeters(int lengthInMeters) {
        this.lengthInMeters = lengthInMeters;
    }

    public int getLengthInMeters() {
        return this.lengthInMeters;
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
    }

    public boolean isAvailable() {
        return this.isAvailable;
    }
}