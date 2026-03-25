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
    }
}
