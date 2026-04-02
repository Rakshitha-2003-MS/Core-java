class UniverseExecutor {

	public static void main(String[] args) {
	
		Universe universe = new Universe();
		
		universe.addGalaxy("Milky Way");
		universe.addGalaxy("Andromeda");
		universe.addGalaxy("Triangulum");
		universe.addGalaxy("Large Magellanic Cloud");
		universe.addGalaxy("Small Magellanic Cloud");
		universe.addGalaxy("Sombrero Galaxy");
		universe.addGalaxy("Whirlpool Galaxy");
		universe.addGalaxy("Cigar Galaxy");
		universe.addGalaxy("Pinwheel Galaxy");
		universe.addGalaxy("Tadpole Galaxy");
		universe.addGalaxy("Centaurus A");
		universe.addGalaxy("M87");
		universe.addGalaxy("Messier 51");
		universe.addGalaxy("Messier 82");
		universe.addGalaxy("Virgo Supercluster");
		universe.addGalaxy("Coma Cluster");
		universe.addGalaxy("Leo Cluster");
		
		universe.getGalaxies();
		
		int galaxyByIndex = 3;
		String galaxy1 = universe.getGalaxyByIndex(galaxyByIndex);
		System.out.println("\nThe galaxy in index " + galaxyByIndex + " is: " + galaxy1);
		
		String indexByGalaxy = "Milky Way";
		int index = universe.getIndexByGalaxyName(indexByGalaxy);
		System.out.println("\nThe index of " + indexByGalaxy + " is: " + index);
		
		boolean updatedGalaxy = universe.updateGalaxy("Milky Way", "MilkyWay Galaxy");
		System.out.println("\nThe updated galaxy is: " + updatedGalaxy);
		
		universe.getGalaxies();
		
		boolean deletedGalaxy = universe.deleteGalaxy("Andromeda");
		System.out.println("\nThe deleted galaxy is: " + deletedGalaxy);
		
		universe.getGalaxies();
		
		System.out.println("\nThe galaxy names array values..");
		String galaxies[] = {
			"Milky Way", "Andromeda", "Triangulum", "Large Magellanic Cloud", "Small Magellanic Cloud",
			"Sombrero Galaxy", "Whirlpool Galaxy", "Cigar Galaxy", "Pinwheel Galaxy", "Tadpole Galaxy",
			"Centaurus A", "M87", "Messier 51", "Messier 82", "Virgo Supercluster", "Coma Cluster", "Leo Cluster"};
		universe.createGalaxies(galaxies, 17);
		
		universe.getGalaxies();
	}
}