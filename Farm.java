class Farm {

    int totalAnimals;

    public int getTotalAnimals() {
        return totalAnimals;
    }

    public void addAnimals(int animalsAdded) {
        totalAnimals = totalAnimals + animalsAdded;
    }

    public void sellAnimals(int animalsSold) {
        totalAnimals = totalAnimals - animalsSold;
    }
}