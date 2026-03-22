class Product {

    int stock;

    public int getStock() {
        return stock;
    }

    public void addStock(int units) {
        stock = stock + units;
    }

    public void removeStock(int units) {
        stock = stock - units;
    }
}