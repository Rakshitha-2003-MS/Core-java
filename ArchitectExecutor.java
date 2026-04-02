class ArchitectExecutor {

	public static void main(String[] args) {
	
		Architect arch = new Architect();

		arch.addInteriorDesign("Modern Minimalist");
		arch.addInteriorDesign("Industrial");
		arch.addInteriorDesign("Scandinavian");
		arch.addInteriorDesign("Bohemian");
		arch.addInteriorDesign("Luxury Glam");
		arch.addInteriorDesign("Rustic Farmhouse");
		arch.addInteriorDesign("Coastal");
		arch.addInteriorDesign("Mid-Century Modern");
		arch.addInteriorDesign("Japandi");
		arch.addInteriorDesign("Art Deco");
		arch.addInteriorDesign("Transitional");

		arch.getInteriorDesignNames();
		
		int designByIndex = 3;
		String design1 = arch.getInteriorDesignByIndex(designByIndex);
		System.out.println("\nThe design in index " + designByIndex + " is: " + design1);
		
		String indexByDesign = "Industrial";
		int index = arch.getIndexByInteriorDesignName(indexByDesign);
		System.out.println("\nThe index of " + indexByDesign + " is: " + index);
		
		boolean updatedDesign = arch.updateInteriorDesign("Modern Minimalist", "Modern Luxury");
		System.out.println("\nThe updated design is: " + updatedDesign);
		
		arch.getInteriorDesignNames();
		
		boolean deletedDesign = arch.deleteInteriorDesign("Bohemian");
		System.out.println("\nThe deleted design is: " + deletedDesign);
		
		arch.getInteriorDesignNames();
		
		System.out.println("\nThe interior design names array values..");
		String interiorDesignNames[] = {
			"Modern Minimalist", "Industrial", "Scandinavian", "Bohemian", "Luxury Glam", "Rustic Farmhouse", "Coastal", "Mid-Century Modern", "Japandi", "Art Deco", "Transitional"};
			
		arch.createInteriorDesignNames(interiorDesignNames, 11);
		
		arch.getInteriorDesignNames();
	}
}