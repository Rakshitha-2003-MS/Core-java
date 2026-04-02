class PhonepeExecutor {

	public static void main(String[] payment){
	
		Phonepe phonepe = new Phonepe();
		
		phonepe.addInsuranceName("Health Insurance");
		phonepe.addInsuranceName("Car Insurance");
		phonepe.addInsuranceName("Two Wheeler Insurance");
		phonepe.addInsuranceName("Home Insurance");
		phonepe.addInsuranceName("Travel Insurance");
		phonepe.addInsuranceName("Life Insurance");
		phonepe.addInsuranceName("Term Life Insurance");
		phonepe.addInsuranceName("Endowment Plan");
		phonepe.addInsuranceName("Child Insurance Plan");
		phonepe.addInsuranceName("Pension Plan");
		phonepe.addInsuranceName("Unit Linked Insurance Plan");
		phonepe.addInsuranceName("Fire Insurance");
		phonepe.addInsuranceName("Marine Insurance");
		phonepe.addInsuranceName("Crop Insurance");
		phonepe.addInsuranceName("Liability Insurance");
		phonepe.addInsuranceName("Shop Insurance");
		phonepe.addInsuranceName("Key Person Insurance");
		phonepe.addInsuranceName("Group Health Insurance");
		phonepe.addInsuranceName("Group Term Life Insurance");
		phonepe.addInsuranceName("Travel Health Insurance");
		phonepe.addInsuranceName("Senior Citizen Health Insurance");
		phonepe.addInsuranceName("Critical Illness Insurance");
		phonepe.addInsuranceName("Accident Insurance");
		phonepe.addInsuranceName("Bite Sized Insurance");
		phonepe.addInsuranceName("Commercial Insurance");
		phonepe.addInsuranceName("Pet Insurance");
		phonepe.addInsuranceName("Super Top Up Health Insurance");

		phonepe.getInsuranceNames();
		
		int insuranceByIndex = 15;
		String insurance1 = phonepe.getInsuranceNameByIndex(insuranceByIndex);
		System.out.println("\nThe insurance in index " + insuranceByIndex + " is: " + insurance1);
		
		String indexByInsurance = "Life Insurance";
		int index = phonepe.getIndexByInsuranceName(indexByInsurance);
		System.out.println("\nThe index of " + indexByInsurance + " is: " + index);
		
		boolean updatedInsurance = phonepe.updateInsuranceName("Health Insurance", "Premium Health Insurance");
		System.out.println("\nThe updated insurance is: " + updatedInsurance);
		
		phonepe.getInsuranceNames();
		
		boolean deletedInsurance = phonepe.deleteInsuranceName("Pet Insurance");
		System.out.println("\nThe deleted insurance is: " + deletedInsurance);
		
		phonepe.getInsuranceNames();
	}
}