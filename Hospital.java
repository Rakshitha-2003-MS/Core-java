class Hospital{

	int hospitalId;
	String hospitalName;
	String[] branches;
	Doctor doctor;
	
	public Hospital(int hospitalId, String hospitalName, String[] branches, Doctor doctor){
	
		this.hospitalId = hospitalId;
		this.hospitalName = hospitalName;
		this.branches = branches;
		this.doctor = doctor;
	}
	
	public void getHospitalDetails(){
	
		System.out.println("The hospital id is: " + this.hospitalId);
		System.out.println("The hospital name is: " +hospitalName);
		this.getBranches();
		this.doctor.getDoctorDetails();
	}
			
	public void getBranches() {
	
       System.out.println("The branches of hospital are:");

        for(String branch : branches) {
            System.out.println(branch);
        }
    }
}
