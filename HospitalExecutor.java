class HospitalExecutor {

    public static void main(String[] hospitalData) {
        MultiSpecialityHospital hospital = new MultiSpecialityHospital();
        hospital.dischargePatients(20);
        hospital.admitPatients(5);
        System.out.println(hospital.getAvailableBeds());
    }
}