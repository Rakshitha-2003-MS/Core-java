class Nasa {

    private int missionId;
    private String missionName;
    private String destination;
    private String launchYear;
    private boolean isCrewed;
    private String vehicle;
    private boolean isOperational;

    public void setMissionId(int missionId) {
        this.missionId = missionId;
    }

    public int getMissionId() {
        return this.missionId;
    }

    public void setMissionName(String missionName) {
        this.missionName = missionName;
    }

    public String getMissionName() {
        return this.missionName;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDestination() {
        return this.destination;
    }

    public void setLaunchYear(String launchYear) {
        this.launchYear = launchYear;
    }

    public String getLaunchYear() {
        return this.launchYear;
    }

    public void setCrewed(boolean isCrewed) {
        this.isCrewed = isCrewed;
    }

    public boolean isCrewed() {
        return this.isCrewed;
    }

    public void setVehicle(String vehicle) {
        this.vehicle = vehicle;
    }

    public String getVehicle() {
        return this.vehicle;
    }

    public void setOperational(boolean isOperational) {
        this.isOperational = isOperational;
    }

    public boolean isOperational() {
        return this.isOperational;
    }

}
