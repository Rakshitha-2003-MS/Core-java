class Graveyard {

    private int graveyardId;
    private String name;
    private String location;
    private int establishedYear;
    private int totalGraves;
    private boolean isHistoric;
    private boolean isNearChurch;

    public void setGraveyardId(int graveyardId) {
        this.graveyardId = graveyardId;
    }

    public int getGraveyardId() {
        return this.graveyardId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getLocation() {
        return this.location;
    }

    public void setEstablishedYear(int establishedYear) {
        this.establishedYear = establishedYear;
    }

    public int getEstablishedYear() {
        return this.establishedYear;
    }

    public void setTotalGraves(int totalGraves) {
        this.totalGraves = totalGraves;
    }

    public int getTotalGraves() {
        return this.totalGraves;
    }

    public void setHistoric(boolean historic) {
        this.isHistoric = historic;
    }

    public boolean isHistoric() {
        return this.isHistoric;
    }

    public void setNearChurch(boolean nearChurch) {
        this.isNearChurch = nearChurch;
    }

    public boolean isNearChurch() {
        return this.isNearChurch;
    }
}