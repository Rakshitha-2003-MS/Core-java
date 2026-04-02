class Patient {

    private int patientId;
    private String name;
    private int age;
    private String gender;
    private String bloodGroup;
    private String disease;
    private boolean isAdmitted;

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public int getPatientId() {
        return this.patientId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getAge() {
        return this.age;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGender() {
        return this.gender;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getBloodGroup() {
        return this.bloodGroup;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getDisease() {
        return this.disease;
    }

    public void setAdmitted(boolean admitted) {
        this.isAdmitted = admitted;
    }

    public boolean isAdmitted() {
        return this.isAdmitted;
    }
}