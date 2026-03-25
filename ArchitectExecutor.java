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
        arch.addInteriorDesign("Mid‑Century Modern");
        arch.addInteriorDesign("Japandi");
        arch.addInteriorDesign("Art Deco");
        arch.addInteriorDesign("Transitional");

        arch.getInteriorDesignNames();
    }
}
