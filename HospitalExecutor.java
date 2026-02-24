class HospitalExecutor{
	public static void main(String[] hospital){
	
	    System.out.println("-----Main Started-----");
		
		String specialization = "Pediatrition";
		String[] doctors = Hospital.findDoctorsBySpecialization(specialization);
        Hospital.getDoctors(doctors);

        specialization = "Cardiac Sciences";
        doctors = Hospital.findDoctorsBySpecialization(specialization);
        Hospital.getDoctors(doctors);
		
		specialization = "Dental Science";
        doctors = Hospital.findDoctorsBySpecialization(specialization);
        Hospital.getDoctors(doctors);
		
		specialization = "Dermatology";
        doctors = Hospital.findDoctorsBySpecialization(specialization);
        Hospital.getDoctors(doctors);
		
		specialization = "ENT";
        doctors = Hospital.findDoctorsBySpecialization(specialization);
        Hospital.getDoctors(doctors);
		
		specialization = "Neurology";
        doctors = Hospital.findDoctorsBySpecialization(specialization);
        Hospital.getDoctors(doctors);

        System.out.println("-----Main Ended-----");
        }


    }