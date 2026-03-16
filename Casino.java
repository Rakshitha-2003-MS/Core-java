class Casino{

    String gameName;
    int tables;
    int entryFee;
    boolean open24Hours;
    String manager;

    public void getCasinoDetails(){
        System.out.println("Game Name: "+this.gameName);
        System.out.println("Tables: "+this.tables);
        System.out.println("Entry Fee: "+this.entryFee);
        System.out.println("Open 24 Hours: "+this.open24Hours);
        System.out.println("Manager: "+this.manager);
    }
}