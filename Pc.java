class Pc{

    int pcId;
    String brand;
    String processor;
    Hardware hardware;

    public void getPcDetails(){
        System.out.println("PC Id: "+this.pcId);
        System.out.println("Brand: "+this.brand);
        System.out.println("Processor: "+this.processor);
        this.hardware.getHardwareDetails();
        System.out.println("---------------------");
    }
}