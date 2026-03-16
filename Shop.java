class Shop{

    String shopName;
    String category;
    int floorNumber;
    String owner;
    boolean open;

    public void getShopDetails(){
        System.out.println("Shop Name: "+this.shopName);
        System.out.println("Category: "+this.category);
        System.out.println("Floor Number: "+this.floorNumber);
        System.out.println("Owner: "+this.owner);
        System.out.println("Open: "+this.open);
    }
}