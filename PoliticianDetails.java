class PoliticianDetails {

    private int politicianId;
    private String politicianName;
    private String partyName;
    private String designation;
    private String constituencyName;
    private int age;
    private boolean incumbent;

    public void setPoliticianId(int politicianId) {
        this.politicianId = politicianId;
    }

    public int getPoliticianId() {
        return this.politicianId;
    }

    public void setPoliticianName(String politicianName) {
        this.politicianName = politicianName;
    }

    public String getPoliticianName() {
        return this.politicianName;
    }

    public void setPartyName(String partyName) {
        this.partyName = partyName;
    }

    public String getPartyName() {
        return this.partyName;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getDesignation() {
        return this.designation;
    }

    public void setConstituencyName(String constituencyName) {
        this.constituencyName = constituencyName;
    }

    public String getConstituencyName() {
        return this.constituencyName;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }

    public void setIncumbent(boolean incumbent) {
        this.incumbent = incumbent;
    }

    public boolean isIncumbent() {
        return this.incumbent;
    }
}