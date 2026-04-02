class CaseEvidence {

    private int evidenceId;
    private String caseNumber;
    private String evidenceType;       
    private String description;
    private String collectedBy;
    private String collectionDate;
    private boolean isAdmissible;

    public void setEvidenceId(int evidenceId) {
        this.evidenceId = evidenceId;
    }

    public int getEvidenceId() {
        return this.evidenceId;
    }

    public void setCaseNumber(String caseNumber) {
        this.caseNumber = caseNumber;
    }

    public String getCaseNumber() {
        return this.caseNumber;
    }

    public void setEvidenceType(String evidenceType) {
        this.evidenceType = evidenceType;
    }

    public String getEvidenceType() {
        return this.evidenceType;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDescription() {
        return this.description;
    }

    public void setCollectedBy(String collectedBy) {
        this.collectedBy = collectedBy;
    }

    public String getCollectedBy() {
        return this.collectedBy;
    }

    public void setCollectionDate(String collectionDate) {
        this.collectionDate = collectionDate;
    }

    public String getCollectionDate() {
        return this.collectionDate;
    }

    public void setAdmissible(boolean admissible) {
        this.isAdmissible = admissible;
    }

    public boolean isAdmissible() {
        return this.isAdmissible;
    }
}