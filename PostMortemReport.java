class PostMortemReport {

    private int reportId;
    private String incidentTitle;
    private String affectedService;
    private String severity;            
    private String startTime;
    private String endTime;
    private boolean wasRootCauseFixed;

    public void setReportId(int reportId) {
        this.reportId = reportId;
    }

    public int getReportId() {
        return this.reportId;
    }

    public void setIncidentTitle(String incidentTitle) {
        this.incidentTitle = incidentTitle;
    }

    public String getIncidentTitle() {
        return this.incidentTitle;
    }

    public void setAffectedService(String affectedService) {
        this.affectedService = affectedService;
    }

    public String getAffectedService() {
        return this.affectedService;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public String getSeverity() {
        return this.severity;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setRootCauseFixed(boolean fixed) {
        this.wasRootCauseFixed = fixed;
    }

    public boolean isRootCauseFixed() {
        return this.wasRootCauseFixed;
    }
}