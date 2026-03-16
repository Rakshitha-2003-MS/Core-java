class Formula1 {

    int teamId;
    String teamName;
    String country;
    Franchise franchise;

    public void getFormulaDetails(){
        System.out.println("Team Id: "+this.teamId);
        System.out.println("Team Name: "+this.teamName);
        System.out.println("Country: "+this.country);
        this.franchise.getFranchiseDetails();
        System.out.println("---------------------------");
    }
}