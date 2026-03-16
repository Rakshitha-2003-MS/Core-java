class Mall{

    int mallId;
    String mallName;
    String location;
    Shop shop;

    public void getMallDetails(){
        System.out.println("Mall Id: "+this.mallId);
        System.out.println("Mall Name: "+this.mallName);
        System.out.println("Location: "+this.location);
        this.shop.getShopDetails();
        System.out.println("----------------------");
    }
}