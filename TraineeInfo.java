class TraineeInfo {

    private int traineeId;
    private String traineeName;
    private String courseName;
    private String batch;
    private String contactNumber;
    private String email;
    private boolean isPlacementEligible;

    public void setTraineeId(int traineeId) {
        this.traineeId = traineeId;
    }

    public int getTraineeId() {
        return this.traineeId;
    }

    public void setTraineeName(String traineeName) {
        this.traineeName = traineeName;
    }

    public String getTraineeName() {
        return this.traineeName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCourseName() {
        return this.courseName;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public String getBatch() {
        return this.batch;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public String getContactNumber() {
        return this.contactNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return this.email;
    }

    public void setPlacementEligible(boolean placementEligible) {
        this.isPlacementEligible = placementEligible;
    }

    public boolean isPlacementEligible() {
        return this.isPlacementEligible;
    }
}