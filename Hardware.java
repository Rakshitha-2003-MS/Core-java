class Hardware{

    String component;
    String manufacturer;
    int capacity;
    String type;
    double price;

    public void getHardwareDetails(){
        System.out.println("Component: "+this.component);
        System.out.println("Manufacturer: "+this.manufacturer);
        System.out.println("Capacity: "+this.capacity);
        System.out.println("Type: "+this.type);
        System.out.println("Price: "+this.price);
    }
}