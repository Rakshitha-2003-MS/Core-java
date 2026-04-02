class IndianArmy {

    private int personnelId;
    private String soldierName;
    private String regiment;
    private String rank;
    private String postingLocation;
    private int yearsOfService;
    private boolean isDeployed;

    public void setPersonnelId(int personnelId) {
        this.personnelId = personnelId;
    }

    public int getPersonnelId() {
        return this.personnelId;
    }

    public void setSoldierName(String soldierName) {
        this.soldierName = soldierName;
    }

    public String getSoldierName() {
        return this.soldierName;
    }

    public void setRegiment(String regiment) {
        this.regiment = regiment;
    }

    public String getRegiment() {
        return this.regiment;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public String getRank() {
        return this.rank;
    }

    public void setPostingLocation(String postingLocation) {
        this.postingLocation = postingLocation;
    }

    public String getPostingLocation() {
        return this.postingLocation;
    }

    public void setYearsOfService(int yearsOfService) {
        this.yearsOfService = yearsOfService;
    }

    public int getYearsOfService() {
        return this.yearsOfService;
    }

    public void setDeployed(boolean isDeployed) {
        this.isDeployed = isDeployed;
    }

    public boolean isDeployed() {
        return this.isDeployed;
    }
}