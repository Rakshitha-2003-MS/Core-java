class HospitalRunner{

	public static void main(String[] treat){
	
		String branches[] = {"Jayanagra", "Rajajinagar"};
		Doctor doctor = new Doctor(1);
	
		Hospital hospital = new Hospital(1, "Agarwals", branches, doctor);
		
		hospital.getHospitalDetails();
	}
}
		
		//hospital.hospitalId = 1;
		