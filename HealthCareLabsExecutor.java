class HealthCareLabsExecutor {
    public static void main(String[] args) {

        boolean createMedicine = HealthCareLabs.createMedicine("Paracetamol", "HealthCareLabs Pvt Ltd", 25.0, "500mg", "12-2027", "Acetaminophen", false, 200);

        HealthCareLabs.getMedicine();
    }
}