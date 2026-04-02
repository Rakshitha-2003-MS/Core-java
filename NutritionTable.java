class NutritionTable {

    private int entryId;
    private String foodName;
    private int calories;
    private double protein;
    private double fat;
    private double carbs;
    private double fiber;

    public void setEntryId(int entryId) {
        this.entryId = entryId;
    }

    public int getEntryId() {
        return this.entryId;
    }

    public void setFoodName(String foodName) {
        this.foodName = foodName;
    }

    public String getFoodName() {
        return this.foodName;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public int getCalories() {
        return this.calories;
    }

    public void setProtein(double protein) {
        this.protein = protein;
    }

    public double getProtein() {
        return this.protein;
    }

    public void setFat(double fat) {
        this.fat = fat;
    }

    public double getFat() {
        return this.fat;
    }

    public void setCarbs(double carbs) {
        this.carbs = carbs;
    }

    public double getCarbs() {
        return this.carbs;
    }

    public void setFiber(double fiber) {
        this.fiber = fiber;
    }

    public double getFiber() {
        return this.fiber;
    }
}