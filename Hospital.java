class Hospital {

    int availableBeds;

    public int getAvailableBeds() {
        return availableBeds;
    }

    public void admitPatients(int patientsAdmitted) {
        availableBeds = availableBeds - patientsAdmitted;
    }

    public void dischargePatients(int patientsDischarged) {
        availableBeds = availableBeds + patientsDischarged;
    }
}
