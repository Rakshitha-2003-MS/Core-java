class PatientExecutor {

    public static void main(String[] patientDetails) {

        Patient patientDiabetes = new Patient();
        patientDiabetes.setPatientId(5001);
        patientDiabetes.setName("Ravi Kumar");
        patientDiabetes.setAge(48);
        patientDiabetes.setGender("Male");
        patientDiabetes.setBloodGroup("B+");
        patientDiabetes.setDisease("Diabetes");
        patientDiabetes.setAdmitted(false);

        System.out.println("The patient id is : " + patientDiabetes.getPatientId());
        System.out.println("The name is : " + patientDiabetes.getName());
        System.out.println("The age is : " + patientDiabetes.getAge());
        System.out.println("The gender is : " + patientDiabetes.getGender());
        System.out.println("The blood group is : " + patientDiabetes.getBloodGroup());
        System.out.println("The disease is : " + patientDiabetes.getDisease());
        System.out.println("The admitted status is : " + patientDiabetes.isAdmitted());
        System.out.println();

        Patient patientHeart = new Patient();
        patientHeart.setPatientId(5002);
        patientHeart.setName("Meera Patel");
        patientHeart.setAge(55);
        patientHeart.setGender("Female");
        patientHeart.setBloodGroup("A+");
        patientHeart.setDisease("Heart Disease");
        patientHeart.setAdmitted(true);

        System.out.println("The patient id is : " + patientHeart.getPatientId());
        System.out.println("The name is : " + patientHeart.getName());
        System.out.println("The age is : " + patientHeart.getAge());
        System.out.println("The gender is : " + patientHeart.getGender());
        System.out.println("The blood group is : " + patientHeart.getBloodGroup());
        System.out.println("The disease is : " + patientHeart.getDisease());
        System.out.println("The admitted status is : " + patientHeart.isAdmitted());
        System.out.println();

        Patient patientHypertension = new Patient();
        patientHypertension.setPatientId(5003);
        patientHypertension.setName("Karthik Nair");
        patientHypertension.setAge(60);
        patientHypertension.setGender("Male");
        patientHypertension.setBloodGroup("O+");
        patientHypertension.setDisease("Hypertension");
        patientHypertension.setAdmitted(false);

        System.out.println("The patient id is : " + patientHypertension.getPatientId());
        System.out.println("The name is : " + patientHypertension.getName());
        System.out.println("The age is : " + patientHypertension.getAge());
        System.out.println("The gender is : " + patientHypertension.getGender());
        System.out.println("The blood group is : " + patientHypertension.getBloodGroup());
        System.out.println("The disease is : " + patientHypertension.getDisease());
        System.out.println("The admitted status is : " + patientHypertension.isAdmitted());
        System.out.println();

        Patient patientAsthma = new Patient();
        patientAsthma.setPatientId(5004);
        patientAsthma.setName("Sneha Reddy");
        patientAsthma.setAge(32);
        patientAsthma.setGender("Female");
        patientAsthma.setBloodGroup("AB+");
        patientAsthma.setDisease("Asthma");
        patientAsthma.setAdmitted(true);

        System.out.println("The patient id is : " + patientAsthma.getPatientId());
        System.out.println("The name is : " + patientAsthma.getName());
        System.out.println("The age is : " + patientAsthma.getAge());
        System.out.println("The gender is : " + patientAsthma.getGender());
        System.out.println("The blood group is : " + patientAsthma.getBloodGroup());
        System.out.println("The disease is : " + patientAsthma.getDisease());
        System.out.println("The admitted status is : " + patientAsthma.isAdmitted());
        System.out.println();

        Patient patientFlu = new Patient();
        patientFlu.setPatientId(5005);
        patientFlu.setName("Anil Sharma");
        patientFlu.setAge(25);
        patientFlu.setGender("Male");
        patientFlu.setBloodGroup("O-");
        patientFlu.setDisease("Flu");
        patientFlu.setAdmitted(false);

        System.out.println("The patient id is : " + patientFlu.getPatientId());
        System.out.println("The name is : " + patientFlu.getName());
        System.out.println("The age is : " + patientFlu.getAge());
        System.out.println("The gender is : " + patientFlu.getGender());
        System.out.println("The blood group is : " + patientFlu.getBloodGroup());
        System.out.println("The disease is : " + patientFlu.getDisease());
        System.out.println("The admitted status is : " + patientFlu.isAdmitted());
        System.out.println();

        Patient patientCancer = new Patient();
        patientCancer.setPatientId(5006);
        patientCancer.setName("Sunita Rao");
        patientCancer.setAge(58);
        patientCancer.setGender("Female");
        patientCancer.setBloodGroup("B-");
        patientCancer.setDisease("Cancer");
        patientCancer.setAdmitted(true);

        System.out.println("The patient id is : " + patientCancer.getPatientId());
        System.out.println("The name is : " + patientCancer.getName());
        System.out.println("The age is : " + patientCancer.getAge());
        System.out.println("The gender is : " + patientCancer.getGender());
        System.out.println("The blood group is : " + patientCancer.getBloodGroup());
        System.out.println("The disease is : " + patientCancer.getDisease());
        System.out.println("The admitted status is : " + patientCancer.isAdmitted());
        System.out.println();

        Patient patientFracture = new Patient();
        patientFracture.setPatientId(5007);
        patientFracture.setName("Rahul Singh");
        patientFracture.setAge(29);
        patientFracture.setGender("Male");
        patientFracture.setBloodGroup("A-");
        patientFracture.setDisease("Fracture");
        patientFracture.setAdmitted(true);

        System.out.println("The patient id is : " + patientFracture.getPatientId());
        System.out.println("The name is : " + patientFracture.getName());
        System.out.println("The age is : " + patientFracture.getAge());
        System.out.println("The gender is : " + patientFracture.getGender());
        System.out.println("The blood group is : " + patientFracture.getBloodGroup());
        System.out.println("The disease is : " + patientFracture.getDisease());
        System.out.println("The admitted status is : " + patientFracture.isAdmitted());
        System.out.println();

        Patient patientKidney = new Patient();
        patientKidney.setPatientId(5008);
        patientKidney.setName("Deepa Iyer");
        patientKidney.setAge(45);
        patientKidney.setGender("Female");
        patientKidney.setBloodGroup("A+");
        patientKidney.setDisease("Kidney Disease");
        patientKidney.setAdmitted(true);

        System.out.println("The patient id is : " + patientKidney.getPatientId());
        System.out.println("The name is : " + patientKidney.getName());
        System.out.println("The age is : " + patientKidney.getAge());
        System.out.println("The gender is : " + patientKidney.getGender());
        System.out.println("The blood group is : " + patientKidney.getBloodGroup());
        System.out.println("The disease is : " + patientKidney.getDisease());
        System.out.println("The admitted status is : " + patientKidney.isAdmitted());
        System.out.println();

        Patient patientMigraine = new Patient();
        patientMigraine.setPatientId(5009);
        patientMigraine.setName("Arjun Joshi");
        patientMigraine.setAge(35);
        patientMigraine.setGender("Male");
        patientMigraine.setBloodGroup("O+");
        patientMigraine.setDisease("Migraine");
        patientMigraine.setAdmitted(false);

        System.out.println("The patient id is : " + patientMigraine.getPatientId());
        System.out.println("The name is : " + patientMigraine.getName());
        System.out.println("The age is : " + patientMigraine.getAge());
        System.out.println("The gender is : " + patientMigraine.getGender());
        System.out.println("The blood group is : " + patientMigraine.getBloodGroup());
        System.out.println("The disease is : " + patientMigraine.getDisease());
        System.out.println("The admitted status is : " + patientMigraine.isAdmitted());
        System.out.println();

        Patient patientInfection = new Patient();
        patientInfection.setPatientId(5010);
        patientInfection.setName("Priya Menon");
        patientInfection.setAge(30);
        patientInfection.setGender("Female");
        patientInfection.setBloodGroup("B+");
        patientInfection.setDisease("Bacterial Infection");
        patientInfection.setAdmitted(true);

        System.out.println("The patient id is : " + patientInfection.getPatientId());
        System.out.println("The name is : " + patientInfection.getName());
        System.out.println("The age is : " + patientInfection.getAge());
        System.out.println("The gender is : " + patientInfection.getGender());
        System.out.println("The blood group is : " + patientInfection.getBloodGroup());
        System.out.println("The disease is : " + patientInfection.getDisease());
        System.out.println("The admitted status is : " + patientInfection.isAdmitted());
    }
}