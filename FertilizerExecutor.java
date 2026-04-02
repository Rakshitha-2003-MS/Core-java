class FertilizerExecutor {

    public static void main(String[] fertilizers) {

        Fertilizer fertUrea = new Fertilizer();
        fertUrea.setFertilizerId(5001);
        fertUrea.setFertilizerName("Urea");
        fertUrea.setBrand("AgroChem");
        fertUrea.setType("Nitrogen");
        fertUrea.setNitrogenContent(46.0);
        fertUrea.setPhosphorusContent(0.0);
        fertUrea.setPotassiumContent(0.0);

        System.out.println("The fertilizer id is : " + fertUrea.getFertilizerId());
        System.out.println("The fertilizer name is : " + fertUrea.getFertilizerName());
        System.out.println("The brand is : " + fertUrea.getBrand());
        System.out.println("The type is : " + fertUrea.getType());
        System.out.println("The nitrogen content is : " + fertUrea.getNitrogenContent());
        System.out.println("The phosphorus content is : " + fertUrea.getPhosphorusContent());
        System.out.println("The potassium content is : " + fertUrea.getPotassiumContent());
        System.out.println();

        Fertilizer fertDAP = new Fertilizer();
        fertDAP.setFertilizerId(5002);
        fertDAP.setFertilizerName("DAP");
        fertDAP.setBrand("NatFert");
        fertDAP.setType("NPK");
        fertDAP.setNitrogenContent(18.0);
        fertDAP.setPhosphorusContent(46.0);
        fertDAP.setPotassiumContent(0.0);

        System.out.println("The fertilizer id is : " + fertDAP.getFertilizerId());
        System.out.println("The fertilizer name is : " + fertDAP.getFertilizerName());
        System.out.println("The brand is : " + fertDAP.getBrand());
        System.out.println("The type is : " + fertDAP.getType());
        System.out.println("The nitrogen content is : " + fertDAP.getNitrogenContent());
        System.out.println("The phosphorus content is : " + fertDAP.getPhosphorusContent());
        System.out.println("The potassium content is : " + fertDAP.getPotassiumContent());
        System.out.println();

        Fertilizer fertCompost = new Fertilizer();
        fertCompost.setFertilizerId(5003);
        fertCompost.setFertilizerName("Manure Compost");
        fertCompost.setBrand("Organica");
        fertCompost.setType("Organic");
        fertCompost.setNitrogenContent(1.5);
        fertCompost.setPhosphorusContent(1.0);
        fertCompost.setPotassiumContent(1.2);

        System.out.println("The fertilizer id is : " + fertCompost.getFertilizerId());
        System.out.println("The fertilizer name is : " + fertCompost.getFertilizerName());
        System.out.println("The brand is : " + fertCompost.getBrand());
        System.out.println("The type is : " + fertCompost.getType());
        System.out.println("The nitrogen content is : " + fertCompost.getNitrogenContent());
        System.out.println("The phosphorus content is : " + fertCompost.getPhosphorusContent());
        System.out.println("The potassium content is : " + fertCompost.getPotassiumContent());
        System.out.println();

        Fertilizer fertVermin = new Fertilizer();
        fertVermin.setFertilizerId(5004);
        fertVermin.setFertilizerName("Vermicompost");
        fertVermin.setBrand("BioGrow");
        fertVermin.setType("Organic");
        fertVermin.setNitrogenContent(1.0);
        fertVermin.setPhosphorusContent(0.5);
        fertVermin.setPotassiumContent(0.7);

        System.out.println("The fertilizer id is : " + fertVermin.getFertilizerId());
        System.out.println("The fertilizer name is : " + fertVermin.getFertilizerName());
        System.out.println("The brand is : " + fertVermin.getBrand());
        System.out.println("The type is : " + fertVermin.getType());
        System.out.println("The nitrogen content is : " + fertVermin.getNitrogenContent());
        System.out.println("The phosphorus content is : " + fertVermin.getPhosphorusContent());
        System.out.println("The potassium content is : " + fertVermin.getPotassiumContent());
        System.out.println();

        Fertilizer fertNPK134846 = new Fertilizer();
        fertNPK134846.setFertilizerId(5005);
        fertNPK134846.setFertilizerName("NPK 13‑48‑46");
        fertNPK134846.setBrand("ChemGrowth");
        fertNPK134846.setType("NPK");
        fertNPK134846.setNitrogenContent(13.0);
        fertNPK134846.setPhosphorusContent(48.0);
        fertNPK134846.setPotassiumContent(46.0);

        System.out.println("The fertilizer id is : " + fertNPK134846.getFertilizerId());
        System.out.println("The fertilizer name is : " + fertNPK134846.getFertilizerName());
        System.out.println("The brand is : " + fertNPK134846.getBrand());
        System.out.println("The type is : " + fertNPK134846.getType());
        System.out.println("The nitrogen content is : " + fertNPK134846.getNitrogenContent());
        System.out.println("The phosphorus content is : " + fertNPK134846.getPhosphorusContent());
        System.out.println("The potassium content is : " + fertNPK134846.getPotassiumContent());
        System.out.println();

        Fertilizer fertPotash = new Fertilizer();
        fertPotash.setFertilizerId(5006);
        fertPotash.setFertilizerName("Muriate of Potash");
        fertPotash.setBrand("PotashCorp");
        fertPotash.setType("Potassium");
        fertPotash.setNitrogenContent(0.0);
        fertPotash.setPhosphorusContent(0.0);
        fertPotash.setPotassiumContent(60.0);

        System.out.println("The fertilizer id is : " + fertPotash.getFertilizerId());
        System.out.println("The fertilizer name is : " + fertPotash.getFertilizerName());
        System.out.println("The brand is : " + fertPotash.getBrand());
        System.out.println("The type is : " + fertPotash.getType());
        System.out.println("The nitrogen content is : " + fertPotash.getNitrogenContent());
        System.out.println("The phosphorus content is : " + fertPotash.getPhosphorusContent());
        System.out.println("The potassium content is : " + fertPotash.getPotassiumContent());
        System.out.println();

        Fertilizer fertPhosphate = new Fertilizer();
        fertPhosphate.setFertilizerId(5007);
        fertPhosphate.setFertilizerName("Single Super Phosphate");
        fertPhosphate.setBrand("GreenPhos");
        fertPhosphate.setType("Phosphorus");
        fertPhosphate.setNitrogenContent(0.0);
        fertPhosphate.setPhosphorusContent(20.0);
        fertPhosphate.setPotassiumContent(0.0);

        System.out.println("The fertilizer id is : " + fertPhosphate.getFertilizerId());
        System.out.println("The fertilizer name is : " + fertPhosphate.getFertilizerName());
        System.out.println("The brand is : " + fertPhosphate.getBrand());
        System.out.println("The type is : " + fertPhosphate.getType());
        System.out.println("The nitrogen content is : " + fertPhosphate.getNitrogenContent());
        System.out.println("The phosphorus content is : " + fertPhosphate.getPhosphorusContent());
        System.out.println("The potassium content is : " + fertPhosphate.getPotassiumContent());
        System.out.println();

        Fertilizer fertFishEmulsion = new Fertilizer();
        fertFishEmulsion.setFertilizerId(5008);
        fertFishEmulsion.setFertilizerName("Fish Emulsion");
        fertFishEmulsion.setBrand("OceanGrow");
        fertFishEmulsion.setType("Organic");
        fertFishEmulsion.setNitrogenContent(5.0);
        fertFishEmulsion.setPhosphorusContent(2.0);
        fertFishEmulsion.setPotassiumContent(2.0);

        System.out.println("The fertilizer id is : " + fertFishEmulsion.getFertilizerId());
        System.out.println("The fertilizer name is : " + fertFishEmulsion.getFertilizerName());
        System.out.println("The brand is : " + fertFishEmulsion.getBrand());
        System.out.println("The type is : " + fertFishEmulsion.getType());
        System.out.println("The nitrogen content is : " + fertFishEmulsion.getNitrogenContent());
        System.out.println("The phosphorus content is : " + fertFishEmulsion.getPhosphorusContent());
        System.out.println("The potassium content is : " + fertFishEmulsion.getPotassiumContent());
        System.out.println();

        Fertilizer fertAmmonia = new Fertilizer();
        fertAmmonia.setFertilizerId(5009);
        fertAmmonia.setFertilizerName("Ammonium Sulphate");
        fertAmmonia.setBrand("NitroChem");
        fertAmmonia.setType("Nitrogen‑Sulphur");
        fertAmmonia.setNitrogenContent(21.0);
        fertAmmonia.setPhosphorusContent(0.0);
        fertAmmonia.setPotassiumContent(0.0);

        System.out.println("The fertilizer id is : " + fertAmmonia.getFertilizerId());
        System.out.println("The fertilizer name is : " + fertAmmonia.getFertilizerName());
        System.out.println("The brand is : " + fertAmmonia.getBrand());
        System.out.println("The type is : " + fertAmmonia.getType());
        System.out.println("The nitrogen content is : " + fertAmmonia.getNitrogenContent());
        System.out.println("The phosphorus content is : " + fertAmmonia.getPhosphorusContent());
        System.out.println("The potassium content is : " + fertAmmonia.getPotassiumContent());
        System.out.println();

        Fertilizer fertNPK102626 = new Fertilizer();
        fertNPK102626.setFertilizerId(5010);
        fertNPK102626.setFertilizerName("NPK 10‑26‑26");
        fertNPK102626.setBrand("MultiGrow");
        fertNPK102626.setType("NPK");
        fertNPK102626.setNitrogenContent(10.0);
        fertNPK102626.setPhosphorusContent(26.0);
        fertNPK102626.setPotassiumContent(26.0);

        System.out.println("The fertilizer id is : " + fertNPK102626.getFertilizerId());
        System.out.println("The fertilizer name is : " + fertNPK102626.getFertilizerName());
        System.out.println("The brand is : " + fertNPK102626.getBrand());
        System.out.println("The type is : " + fertNPK102626.getType());
        System.out.println("The nitrogen content is : " + fertNPK102626.getNitrogenContent());
        System.out.println("The phosphorus content is : " + fertNPK102626.getPhosphorusContent());
        System.out.println("The potassium content is : " + fertNPK102626.getPotassiumContent());
    }
}