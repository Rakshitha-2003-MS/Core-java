class Hospital{
	
	public static String[] findDoctorsBySpecialization(String specialization){
		System.out.println("Invoked findDoctorsBySpecialization...\n");
		
		if(specialization == "Pediatrition"){
			String[] pediatritionDoctors ={"Dr.Drushti Agarwal","Dr.Mansi","Dr.Kiran","Dr.Sneha","Dr.Rahul","Dr.Pooja","Dr.Akshay","Dr.Megha","Dr.Nikhil","Dr.Varun","Dr.Shalini","Dr.Tarun","Dr.Ajay","Dr.Ritika","Dr.Kavya"};
			
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return pediatritionDoctors;
		}	
		else if(specialization == "Cardiac Sciences"){
			String[] cardiacDoctors ={"Dr.Karna","Dr.Arun","Dr.Sharath","Dr.Vinay","Dr.Deepak","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Ramesh","Dr.Krishna","Dr.Suraj","Dr.Naveen","Dr.Divya"};
			
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return cardiacDoctors;
		}
		else if(specialization == "Dental Science"){
			String[] dentalDoctors ={"Dr.Anil","Dr.Sneha","Dr.Pooja","Dr.Raj","Dr.Kiran","Dr.Chandana","Dr.Suraj","Dr.Shalini","Dr.Krishna","Dr.Aishwarya","Dr.Veena","Dr.Hema","Dr.Samir","Dr.Nidhi","Dr.Akash"};
			
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return dentalDoctors;
		}
		else if(specialization == "Dermatology"){
			String[] dermatologyDoctors ={"Dr.Mansi","Dr.Ritika","Dr.Akshay","Dr.Jyothi","Dr.Tarun","Dr.Neha","Dr.Pallavi","Dr.Manjunath","Dr.Rachana","Dr.Kishore","Dr.Varun","Dr.Shruthi","Dr.Ajay","Dr.Preeti","Dr.Ravi"};
			
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return dermatologyDoctors;
		}
		else if(specialization == "ENT"){
			String[] entDoctors ={"Dr.Rahul","Dr.Sneha","Dr.Pooja","Dr.Kiran","Dr.Akshay","Dr.Megha","Dr.Nikhil","Dr.Varun","Dr.Shalini","Dr.Tarun","Dr.Ajay","Dr.Ritika","Dr.Kavya","Dr.Deepak","Dr.Suraj"};
			
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return entDoctors;
		}
		else if(specialization == "Neurology"){
			String[] neurologyDoctors ={"Dr.Vinay","Dr.Sharath","Dr.Karna","Dr.Arun","Dr.Deepak","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Ramesh","Dr.Krishna","Dr.Suraj","Dr.Naveen","Dr.Divya"};
			
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return neurologyDoctors;
		}
		
		
		
		
		
		else {
				System.out.println("\nSpecialization Not found here..." + specialization);
			}
		
		return null;
	}
	
	public static void getDoctors(String[] doctors){
		System.out.println("\nFetching Doctors....");
		
		for(String doctor : doctors){
			System.out.println(doctor);
		}
		System.out.println("\nDoctors lists are here...");
	}
}
		
		
		
			