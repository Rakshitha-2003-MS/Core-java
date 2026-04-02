class Medicine {

    private int medicineId;
    private String medicineName;
    private String brand;
    private String category;      
    private double price;
    private int stockQuantity;
    private boolean isPrescriptionRequired;

    public void setMedicineId(int medicineId) {
        this.medicineId = medicineId;
    }

    public int getMedicineId() {
        return this.medicineId;
    }

    public void setMedicineName(String medicineName) {
        this.medicineName = medicineName;
    }

    public String getMedicineName() {
        return this.medicineName;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getBrand() {
        return this.brand;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getCategory() {
        return this.category;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return this.price;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public int getStockQuantity() {
        return this.stockQuantity;
    }

    public void setPrescriptionRequired(boolean prescriptionRequired) {
        this.isPrescriptionRequired = prescriptionRequired;
    }

    public boolean isPrescriptionRequired() {
        return this.isPrescriptionRequired;
    }
}