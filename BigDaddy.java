class BigDaddy{

    int casinoId;
    String location;
    String shipName;
    Casino casino;

    public void getBigDaddyDetails(){
        System.out.println("Casino Id: "+this.casinoId);
        System.out.println("Location: "+this.location);
        System.out.println("Ship Name: "+this.shipName);
        this.casino.getCasinoDetails();
        System.out.println("---------------------");
    }
}