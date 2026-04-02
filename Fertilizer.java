class Fertilizer {

    private int fertilizerId;
    private String fertilizerName;
    private String brand;
    private String type;            
    private double nitrogenContent;
    private double phosphorusContent;
    private double potassiumContent;

    public void setFertilizerId(int fertilizerId) {
        this.fertilizerId = fertilizerId;
    }

    public int getFertilizerId() {
        return this.fertilizerId;
    }

    public void setFertilizerName(String fertilizerName) {
        this.fertilizerName = fertilizerName;
    }

    public String getFertilizerName() {
        return this.fertilizerName;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return this.brand;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getType() {
        return this.type;
    }

    public void setNitrogenContent(double nitrogenContent) {
        this.nitrogenContent = nitrogenContent;
    }

    public double getNitrogenContent() {
        return this.nitrogenContent;
    }

    public void setPhosphorusContent(double phosphorusContent) {
        this.phosphorusContent = phosphorusContent;
    }

    public double getPhosphorusContent() {
        return this.phosphorusContent;
    }

    public void setPotassiumContent(double potassiumContent) {
        this.potassiumContent = potassiumContent;
    }

    public double getPotassiumContent() {
        return this.potassiumContent;
    }
}