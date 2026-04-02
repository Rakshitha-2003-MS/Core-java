class LoanApplication {

    private int applicationId;
    private String applicantName;
    private String email;
    private double requestedAmount;
    private int tenureInYears;
    private double interestRate;
    private String status;        

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public int getApplicationId() {
        return this.applicationId;
    }

    public void setApplicantName(String applicantName) {
        this.applicantName = applicantName;
    }

    public String getApplicantName() {
        return this.applicantName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return this.email;
    }

    public void setRequestedAmount(double requestedAmount) {
        this.requestedAmount = requestedAmount;
    }

    public double getRequestedAmount() {
        return this.requestedAmount;
    }

    public void setTenureInYears(int tenureInYears) {
        this.tenureInYears = tenureInYears;
    }

    public int getTenureInYears() {
        return this.tenureInYears;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return this.interestRate;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return this.status;
    }
}