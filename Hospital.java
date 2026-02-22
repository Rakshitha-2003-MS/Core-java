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
		else if(specialization == "Diabetology Or Endocrinology"){
			String[] diabetologyDoctors ={"Dr.Rahul","Dr.Pooja","Dr.Akshay","Dr.Megha","Dr.Nikhil","Dr.Varun","Dr.Shalini","Dr.Tarun","Dr.Ajay","Dr.Ritika","Dr.Kavya","Dr.Deepak","Dr.Suraj","Dr.Anil","Dr.Sneha"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return diabetologyDoctors;
		}
		else if(specialization == "Emergency and Trauma"){
			String[] emergencyDoctors ={"Dr.Kiran","Dr.Ramesh","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Vinay","Dr.Sharath","Dr.Karna","Dr.Arun","Dr.Deepak","Dr.Krishna","Dr.Suraj","Dr.Naveen"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return emergencyDoctors;
		}

		else if(specialization == "Foetal Medicine"){
			String[] foetalDoctors ={"Dr.Divya","Dr.Megha","Dr.Nikhil","Dr.Varun","Dr.Shalini","Dr.Tarun","Dr.Ajay","Dr.Ritika","Dr.Kavya","Dr.Deepak","Dr.Suraj","Dr.Anil","Dr.Sneha","Dr.Pooja","Dr.Raj"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return foetalDoctors;
		}
		else if(specialization == "Gastroenterology and Hepatobiliary Sciences"){
			String[] gastroDoctors ={"Dr.Karna","Dr.Arun","Dr.Sharath","Dr.Vinay","Dr.Deepak","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Ramesh","Dr.Krishna","Dr.Suraj","Dr.Naveen","Dr.Divya"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return gastroDoctors;
		}
		else if(specialization == "General Surgery"){
			String[] surgeryDoctors ={"Dr.Anil","Dr.Sneha","Dr.Pooja","Dr.Raj","Dr.Kiran","Dr.Chandana","Dr.Suraj","Dr.Shalini","Dr.Krishna","Dr.Aishwarya","Dr.Veena","Dr.Hema","Dr.Samir","Dr.Nidhi","Dr.Akash"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return surgeryDoctors;
		}
		else if(specialization == "Haematology"){
			String[] haematologyDoctors ={"Dr.Mansi","Dr.Ritika","Dr.Akshay","Dr.Jyothi","Dr.Tarun","Dr.Neha","Dr.Pallavi","Dr.Manjunath","Dr.Rachana","Dr.Kishore","Dr.Varun","Dr.Shruthi","Dr.Ajay","Dr.Preeti","Dr.Ravi"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return haematologyDoctors;
		}
		else if(specialization == "Infectious Diseases"){
			String[] infectiousDoctors ={"Dr.Rahul","Dr.Sneha","Dr.Pooja","Dr.Kiran","Dr.Akshay","Dr.Megha","Dr.Nikhil","Dr.Varun","Dr.Shalini","Dr.Tarun","Dr.Ajay","Dr.Ritika","Dr.Kavya","Dr.Deepak","Dr.Suraj"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return infectiousDoctors;
		}
		else if(specialization == "Infertility medicine"){
			String[] infertilityDoctors ={"Dr.Divya","Dr.Megha","Dr.Nikhil","Dr.Varun","Dr.Shalini","Dr.Tarun","Dr.Ajay","Dr.Ritika","Dr.Kavya","Dr.Deepak","Dr.Suraj","Dr.Anil","Dr.Sneha","Dr.Pooja","Dr.Raj"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return infertilityDoctors;
		}
		else if(specialization == "Internal Medicine"){
			String[] internalDoctors ={"Dr.Karna","Dr.Arun","Dr.Sharath","Dr.Vinay","Dr.Deepak","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Ramesh","Dr.Krishna","Dr.Suraj","Dr.Naveen","Dr.Divya"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return internalDoctors;
		}
		else if(specialization == "Mental Health and Behavioural Sciences"){
			String[] mentalDoctors ={"Dr.Mansi","Dr.Ritika","Dr.Akshay","Dr.Jyothi","Dr.Tarun","Dr.Neha","Dr.Pallavi","Dr.Manjunath","Dr.Rachana","Dr.Kishore","Dr.Varun","Dr.Shruthi","Dr.Ajay","Dr.Preeti","Dr.Ravi"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return mentalDoctors;
		}
		else if(specialization == "Nephrology"){
			String[] nephrologyDoctors ={"Dr.Kiran","Dr.Ramesh","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Vinay","Dr.Sharath","Dr.Karna","Dr.Arun","Dr.Deepak","Dr.Krishna","Dr.Suraj","Dr.Naveen"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return nephrologyDoctors;
		}
		else if(specialization == "Neurointerventional Radiology"){
			String[] neurointerventionalDoctors ={"Dr.Divya","Dr.Megha","Dr.Nikhil","Dr.Varun","Dr.Shalini","Dr.Tarun","Dr.Ajay","Dr.Ritika","Dr.Kavya","Dr.Deepak","Dr.Suraj","Dr.Anil","Dr.Sneha","Dr.Pooja","Dr.Raj"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return neurointerventionalDoctors;
		}
		else if(specialization == "Neurology"){
			String[] neurologyDoctors ={"Dr.Karna","Dr.Arun","Dr.Sharath","Dr.Vinay","Dr.Deepak","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Ramesh","Dr.Krishna","Dr.Suraj","Dr.Naveen","Dr.Divya"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return neurologyDoctors;
		}
		else if(specialization == "Neurosurgery"){
			String[] neurosurgeryDoctors ={"Dr.Mansi","Dr.Ritika","Dr.Akshay","Dr.Jyothi","Dr.Tarun","Dr.Neha","Dr.Pallavi","Dr.Manjunath","Dr.Rachana","Dr.Kishore","Dr.Varun","Dr.Shruthi","Dr.Ajay","Dr.Preeti","Dr.Ravi"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return neurosurgeryDoctors;
		}
		else if(specialization == "Obstetrics and Gynaecology"){
			String[] obstetricsDoctors ={"Dr.Divya","Dr.Megha","Dr.Nikhil","Dr.Varun","Dr.Shalini","Dr.Tarun","Dr.Ajay","Dr.Ritika","Dr.Kavya","Dr.Deepak","Dr.Suraj","Dr.Anil","Dr.Sneha","Dr.Pooja","Dr.Raj"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return obstetricsDoctors;
		}
		else if(specialization == "Oncology"){
			String[] oncologyDoctors ={"Dr.Karna","Dr.Arun","Dr.Sharath","Dr.Vinay","Dr.Deepak","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Ramesh","Dr.Krishna","Dr.Suraj","Dr.Naveen","Dr.Divya"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return oncologyDoctors;
		}
		else if(specialization == "Ophthalmology"){
			String[] ophthalmologyDoctors ={"Dr.Mansi","Dr.Ritika","Dr.Akshay","Dr.Jyothi","Dr.Tarun","Dr.Neha","Dr.Pallavi","Dr.Manjunath","Dr.Rachana","Dr.Kishore","Dr.Varun","Dr.Shruthi","Dr.Ajay","Dr.Preeti","Dr.Ravi"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return ophthalmologyDoctors;
		}
		else if(specialization == "Organ Transplant"){
			String[] organDoctors ={"Dr.Kiran","Dr.Ramesh","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Vinay","Dr.Sharath","Dr.Karna","Dr.Arun","Dr.Deepak","Dr.Krishna","Dr.Suraj","Dr.Naveen"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return organDoctors;
		}
		else if(specialization == "Orthopaedics"){
			String[] orthoDoctors ={"Dr.Anil","Dr.Sneha","Dr.Pooja","Dr.Raj","Dr.Kiran","Dr.Chandana","Dr.Suraj","Dr.Shalini","Dr.Krishna","Dr.Aishwarya","Dr.Veena","Dr.Hema","Dr.Samir","Dr.Nidhi","Dr.Akash"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return orthoDoctors;
		}
		else if(specialization == "Paediatrics"){
			String[] paediatricsDoctors ={"Dr.Drushti Agarwal","Dr.Mansi","Dr.Kiran","Dr.Sneha","Dr.Rahul","Dr.Pooja","Dr.Akshay","Dr.Megha","Dr.Nikhil","Dr.Varun","Dr.Shalini","Dr.Tarun","Dr.Ajay","Dr.Ritika","Dr.Kavya"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return paediatricsDoctors;
		}
		else if(specialization == "Physiotherapy and Rehabilitation"){
			String[] physioDoctors ={"Dr.Karna","Dr.Arun","Dr.Sharath","Dr.Vinay","Dr.Deepak","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Ramesh","Dr.Krishna","Dr.Suraj","Dr.Naveen","Dr.Divya"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return physioDoctors;
		}
		else if(specialization == "Plastic and Reconstructive Surgery"){
			String[] plasticDoctors ={"Dr.Mansi","Dr.Ritika","Dr.Akshay","Dr.Jyothi","Dr.Tarun","Dr.Neha","Dr.Pallavi","Dr.Manjunath","Dr.Rachana","Dr.Kishore","Dr.Varun","Dr.Shruthi","Dr.Ajay","Dr.Preeti","Dr.Ravi"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return plasticDoctors;
		}
		else if(specialization == "Pulmonology"){
			String[] pulmonologyDoctors ={"Dr.Kiran","Dr.Ramesh","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Vinay","Dr.Sharath","Dr.Karna","Dr.Arun","Dr.Deepak","Dr.Krishna","Dr.Suraj","Dr.Naveen"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return pulmonologyDoctors;
		}
		else if(specialization == "Radiology"){
			String[] radiologyDoctors ={"Dr.Divya","Dr.Megha","Dr.Nikhil","Dr.Varun","Dr.Shalini","Dr.Tarun","Dr.Ajay","Dr.Ritika","Dr.Kavya","Dr.Deepak","Dr.Suraj","Dr.Anil","Dr.Sneha","Dr.Pooja","Dr.Raj"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return radiologyDoctors;
		}
		else if(specialization == "Rheumatology"){
			String[] rheumatologyDoctors ={"Dr.Karna","Dr.Arun","Dr.Sharath","Dr.Vinay","Dr.Deepak","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Ramesh","Dr.Krishna","Dr.Suraj","Dr.Naveen","Dr.Divya"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return rheumatologyDoctors;
		}
		else if(specialization == "Support Specialties"){
			String[] supportDoctors ={"Dr.Mansi","Dr.Ritika","Dr.Akshay","Dr.Jyothi","Dr.Tarun","Dr.Neha","Dr.Pallavi","Dr.Manjunath","Dr.Rachana","Dr.Kishore","Dr.Varun","Dr.Shruthi","Dr.Ajay","Dr.Preeti","Dr.Ravi"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return supportDoctors;
		}
		else if(specialization == "Thoracic Surgery"){
			String[] thoracicDoctors ={"Dr.Kiran","Dr.Ramesh","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Vinay","Dr.Sharath","Dr.Karna","Dr.Arun","Dr.Deepak","Dr.Krishna","Dr.Suraj","Dr.Naveen"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return thoracicDoctors;
		}
		else if(specialization == "Transfusion Medicine"){
			String[] transfusionDoctors ={"Dr.Divya","Dr.Megha","Dr.Nikhil","Dr.Varun","Dr.Shalini","Dr.Tarun","Dr.Ajay","Dr.Ritika","Dr.Kavya","Dr.Deepak","Dr.Suraj","Dr.Anil","Dr.Sneha","Dr.Pooja","Dr.Raj"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return transfusionDoctors;
		}
		else if(specialization == "Urology"){
			String[] urologyDoctors ={"Dr.Karna","Dr.Arun","Dr.Sharath","Dr.Vinay","Dr.Deepak","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Ramesh","Dr.Krishna","Dr.Suraj","Dr.Naveen","Dr.Divya"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return urologyDoctors;
		}
		else if(specialization == "Endocrine Surgery"){
			String[] endocrineDoctors ={"Dr.Mansi","Dr.Ritika","Dr.Akshay","Dr.Jyothi","Dr.Tarun","Dr.Neha","Dr.Pallavi","Dr.Manjunath","Dr.Rachana","Dr.Kishore","Dr.Varun","Dr.Shruthi","Dr.Ajay","Dr.Preeti","Dr.Ravi"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return endocrineDoctors;
		}
		else if(specialization == "Vascular Surgery"){
			String[] vascularDoctors ={"Dr.Kiran","Dr.Ramesh","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Vinay","Dr.Sharath","Dr.Karna","Dr.Arun","Dr.Deepak","Dr.Krishna","Dr.Suraj","Dr.Naveen"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return vascularDoctors;
		}
		else if(specialization == "Liver Transplant and Hepatobiliary Sciences"){
			String[] liverDoctors ={"Dr.Divya","Dr.Megha","Dr.Nikhil","Dr.Varun","Dr.Shalini","Dr.Tarun","Dr.Ajay","Dr.Ritika","Dr.Kavya","Dr.Deepak","Dr.Suraj","Dr.Anil","Dr.Sneha","Dr.Pooja","Dr.Raj"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return liverDoctors;
		}
		else if(specialization == "Palliative Medicine"){
			String[] palliativeDoctors ={"Dr.Karna","Dr.Arun","Dr.Sharath","Dr.Vinay","Dr.Deepak","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Ramesh","Dr.Krishna","Dr.Suraj","Dr.Naveen","Dr.Divya"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return palliativeDoctors;
		}
		else if(specialization == "Medical Genetics"){
			String[] geneticsDoctors ={"Dr.Mansi","Dr.Ritika","Dr.Akshay","Dr.Jyothi","Dr.Tarun","Dr.Neha","Dr.Pallavi","Dr.Manjunath","Dr.Rachana","Dr.Kishore","Dr.Varun","Dr.Shruthi","Dr.Ajay","Dr.Preeti","Dr.Ravi"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return geneticsDoctors;
		}
		else if(specialization == "Pain and Palliative Medicine"){
			String[] painDoctors ={"Dr.Kiran","Dr.Ramesh","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Vinay","Dr.Sharath","Dr.Karna","Dr.Arun","Dr.Deepak","Dr.Krishna","Dr.Suraj","Dr.Naveen"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return painDoctors;
		}
		else if(specialization == "Geriatric Medicine"){
			String[] geriatricDoctors ={"Dr.Divya","Dr.Megha","Dr.Nikhil","Dr.Varun","Dr.Shalini","Dr.Tarun","Dr.Ajay","Dr.Ritika","Dr.Kavya","Dr.Deepak","Dr.Suraj","Dr.Anil","Dr.Sneha","Dr.Pooja","Dr.Raj"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return geriatricDoctors;
		}
		else if(specialization == "Critical Care"){
			String[] criticalDoctors ={"Dr.Karna","Dr.Arun","Dr.Sharath","Dr.Vinay","Dr.Deepak","Dr.Aditya","Dr.Latha","Dr.Harish","Dr.Priya","Dr.Sowmya","Dr.Ramesh","Dr.Krishna","Dr.Suraj","Dr.Naveen","Dr.Divya"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return criticalDoctors;
		}
		else if(specialization == "Nuclear Medicine"){
			String[] nuclearDoctors ={"Dr.Mansi","Dr.Ritika","Dr.Akshay","Dr.Jyothi","Dr.Tarun","Dr.Neha","Dr.Pallavi","Dr.Manjunath","Dr.Rachana","Dr.Kishore","Dr.Varun","Dr.Shruthi","Dr.Ajay","Dr.Preeti","Dr.Ravi"};
			System.out.println("\nEnd of findDoctorsBySpecialization...");
			return nuclearDoctors;
		}
		else {
				System.out.println("\n...Specialization Not found here..." + specialization);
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
		
		
		
			