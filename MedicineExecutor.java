class MedicineExecutor {

    public static void main(String[] medicines) {

        Medicine medicineParacetamol = new Medicine();
        medicineParacetamol.setMedicineId(9001);
        medicineParacetamol.setMedicineName("Paracetamol");
        medicineParacetamol.setBrand("Dolo");
        medicineParacetamol.setCategory("Painkiller");
        medicineParacetamol.setPrice(10.50);
        medicineParacetamol.setStockQuantity(500);
        medicineParacetamol.setPrescriptionRequired(false);

        System.out.println("The medicine id is : " + medicineParacetamol.getMedicineId());
        System.out.println("The medicine name is : " + medicineParacetamol.getMedicineName());
        System.out.println("The brand is : " + medicineParacetamol.getBrand());
        System.out.println("The category is : " + medicineParacetamol.getCategory());
        System.out.println("The price is : " + medicineParacetamol.getPrice());
        System.out.println("The stock quantity is : " + medicineParacetamol.getStockQuantity());
        System.out.println("The prescription required status is : " + medicineParacetamol.isPrescriptionRequired());
        System.out.println();

        Medicine medicineAmoxicillin = new Medicine();
        medicineAmoxicillin.setMedicineId(9002);
        medicineAmoxicillin.setMedicineName("Amoxicillin");
        medicineAmoxicillin.setBrand("MedLife");
        medicineAmoxicillin.setCategory("Antibiotic");
        medicineAmoxicillin.setPrice(45.00);
        medicineAmoxicillin.setStockQuantity(200);
        medicineAmoxicillin.setPrescriptionRequired(true);

        System.out.println("The medicine id is : " + medicineAmoxicillin.getMedicineId());
        System.out.println("The medicine name is : " + medicineAmoxicillin.getMedicineName());
        System.out.println("The brand is : " + medicineAmoxicillin.getBrand());
        System.out.println("The category is : " + medicineAmoxicillin.getCategory());
        System.out.println("The price is : " + medicineAmoxicillin.getPrice());
        System.out.println("The stock quantity is : " + medicineAmoxicillin.getStockQuantity());
        System.out.println("The prescription required status is : " + medicineAmoxicillin.isPrescriptionRequired());
        System.out.println();

        Medicine medicineIbuprofen = new Medicine();
        medicineIbuprofen.setMedicineId(9003);
        medicineIbuprofen.setMedicineName("Ibuprofen");
        medicineIbuprofen.setBrand("Crosin");
        medicineIbuprofen.setCategory("Painkiller");
        medicineIbuprofen.setPrice(25.00);
        medicineIbuprofen.setStockQuantity(300);
        medicineIbuprofen.setPrescriptionRequired(false);

        System.out.println("The medicine id is : " + medicineIbuprofen.getMedicineId());
        System.out.println("The medicine name is : " + medicineIbuprofen.getMedicineName());
        System.out.println("The brand is : " + medicineIbuprofen.getBrand());
        System.out.println("The category is : " + medicineIbuprofen.getCategory());
        System.out.println("The price is : " + medicineIbuprofen.getPrice());
        System.out.println("The stock quantity is : " + medicineIbuprofen.getStockQuantity());
        System.out.println("The prescription required status is : " + medicineIbuprofen.isPrescriptionRequired());
        System.out.println();

        Medicine medicineOmeprazole = new Medicine();
        medicineOmeprazole.setMedicineId(9004);
        medicineOmeprazole.setMedicineName("Omeprazole");
        medicineOmeprazole.setBrand("Gastor");
        medicineOmeprazole.setCategory("Antacid");
        medicineOmeprazole.setPrice(120.00);
        medicineOmeprazole.setStockQuantity(150);
        medicineOmeprazole.setPrescriptionRequired(true);

        System.out.println("The medicine id is : " + medicineOmeprazole.getMedicineId());
        System.out.println("The medicine name is : " + medicineOmeprazole.getMedicineName());
        System.out.println("The brand is : " + medicineOmeprazole.getBrand());
        System.out.println("The category is : " + medicineOmeprazole.getCategory());
        System.out.println("The price is : " + medicineOmeprazole.getPrice());
        System.out.println("The stock quantity is : " + medicineOmeprazole.getStockQuantity());
        System.out.println("The prescription required status is : " + medicineOmeprazole.isPrescriptionRequired());
        System.out.println();

        Medicine medicineMetformin = new Medicine();
        medicineMetformin.setMedicineId(9005);
        medicineMetformin.setMedicineName("Metformin");
        medicineMetformin.setBrand("Glucophage");
        medicineMetformin.setCategory("Diabetes");
        medicineMetformin.setPrice(60.00);
        medicineMetformin.setStockQuantity(180);
        medicineMetformin.setPrescriptionRequired(true);

        System.out.println("The medicine id is : " + medicineMetformin.getMedicineId());
        System.out.println("The medicine name is : " + medicineMetformin.getMedicineName());
        System.out.println("The brand is : " + medicineMetformin.getBrand());
        System.out.println("The category is : " + medicineMetformin.getCategory());
        System.out.println("The price is : " + medicineMetformin.getPrice());
        System.out.println("The stock quantity is : " + medicineMetformin.getStockQuantity());
        System.out.println("The prescription required status is : " + medicineMetformin.isPrescriptionRequired());
        System.out.println();

        Medicine medicineAmlodipine = new Medicine();
        medicineAmlodipine.setMedicineId(9006);
        medicineAmlodipine.setMedicineName("Amlodipine");
        medicineAmlodipine.setBrand("Amlogs");
        medicineAmlodipine.setCategory("Hypertension");
        medicineAmlodipine.setPrice(35.00);
        medicineAmlodipine.setStockQuantity(220);
        medicineAmlodipine.setPrescriptionRequired(true);

        System.out.println("The medicine id is : " + medicineAmlodipine.getMedicineId());
        System.out.println("The medicine name is : " + medicineAmlodipine.getMedicineName());
        System.out.println("The brand is : " + medicineAmlodipine.getBrand());
        System.out.println("The category is : " + medicineAmlodipine.getCategory());
        System.out.println("The price is : " + medicineAmlodipine.getPrice());
        System.out.println("The stock quantity is : " + medicineAmlodipine.getStockQuantity());
        System.out.println("The prescription required status is : " + medicineAmlodipine.isPrescriptionRequired());
        System.out.println();

        Medicine medicineAtorvastatin = new Medicine();
        medicineAtorvastatin.setMedicineId(9007);
        medicineAtorvastatin.setMedicineName("Atorvastatin");
        medicineAtorvastatin.setBrand("Lipex");
        medicineAtorvastatin.setCategory("Cholesterol");
        medicineAtorvastatin.setPrice(140.00);
        medicineAtorvastatin.setStockQuantity(100);
        medicineAtorvastatin.setPrescriptionRequired(true);

        System.out.println("The medicine id is : " + medicineAtorvastatin.getMedicineId());
        System.out.println("The medicine name is : " + medicineAtorvastatin.getMedicineName());
        System.out.println("The brand is : " + medicineAtorvastatin.getBrand());
        System.out.println("The category is : " + medicineAtorvastatin.getCategory());
        System.out.println("The price is : " + medicineAtorvastatin.getPrice());
        System.out.println("The stock quantity is : " + medicineAtorvastatin.getStockQuantity());
        System.out.println("The prescription required status is : " + medicineAtorvastatin.isPrescriptionRequired());
        System.out.println();

        Medicine medicineLevocetirizine = new Medicine();
        medicineLevocetirizine.setMedicineId(9008);
        medicineLevocetirizine.setMedicineName("Levocetirizine");
        medicineLevocetirizine.setBrand("Xyzal");
        medicineLevocetirizine.setCategory("Antihistamine");
        medicineLevocetirizine.setPrice(120.00);
        medicineLevocetirizine.setStockQuantity(250);
        medicineLevocetirizine.setPrescriptionRequired(false);

        System.out.println("The medicine id is : " + medicineLevocetirizine.getMedicineId());
        System.out.println("The medicine name is : " + medicineLevocetirizine.getMedicineName());
        System.out.println("The brand is : " + medicineLevocetirizine.getBrand());
        System.out.println("The category is : " + medicineLevocetirizine.getCategory());
        System.out.println("The price is : " + medicineLevocetirizine.getPrice());
        System.out.println("The stock quantity is : " + medicineLevocetirizine.getStockQuantity());
        System.out.println("The prescription required status is : " + medicineLevocetirizine.isPrescriptionRequired());
        System.out.println();

        Medicine medicineAspirin = new Medicine();
        medicineAspirin.setMedicineId(9009);
        medicineAspirin.setMedicineName("Aspirin");
        medicineAspirin.setBrand("Disprin");
        medicineAspirin.setCategory("Painkiller");
        medicineAspirin.setPrice(80.00);
        medicineAspirin.setStockQuantity(350);
        medicineAspirin.setPrescriptionRequired(false);

        System.out.println("The medicine id is : " + medicineAspirin.getMedicineId());
        System.out.println("The medicine name is : " + medicineAspirin.getMedicineName());
        System.out.println("The brand is : " + medicineAspirin.getBrand());
        System.out.println("The category is : " + medicineAspirin.getCategory());
        System.out.println("The price is : " + medicineAspirin.getPrice());
        System.out.println("The stock quantity is : " + medicineAspirin.getStockQuantity());
        System.out.println("The prescription required status is : " + medicineAspirin.isPrescriptionRequired());
        System.out.println();

        Medicine medicineSalbutamol = new Medicine();
        medicineSalbutamol.setMedicineId(9010);
        medicineSalbutamol.setMedicineName("Salbutamol");
        medicineSalbutamol.setBrand("Aerolin");
        medicineSalbutamol.setCategory("Asthma");
        medicineSalbutamol.setPrice(180.00);
        medicineSalbutamol.setStockQuantity(80);
        medicineSalbutamol.setPrescriptionRequired(true);

        System.out.println("The medicine id is : " + medicineSalbutamol.getMedicineId());
        System.out.println("The medicine name is : " + medicineSalbutamol.getMedicineName());
        System.out.println("The brand is : " + medicineSalbutamol.getBrand());
        System.out.println("The category is : " + medicineSalbutamol.getCategory());
        System.out.println("The price is : " + medicineSalbutamol.getPrice());
        System.out.println("The stock quantity is : " + medicineSalbutamol.getStockQuantity());
        System.out.println("The prescription required status is : " + medicineSalbutamol.isPrescriptionRequired());

    }
}