class LinkedInRunner {

    public static void main(String[] args) {
        System.out.println("Main Started");

        LinkedIn linkedIn = new LinkedIn();

        LinkedInAccount firstUser = new LinkedInAccount();
        firstUser.setUserId(1);
        firstUser.setFullName("Rakshitha M S");
        firstUser.setEmail("rakshitha901@gmail.com");
        firstUser.setPassword("Rakshi@901");
        firstUser.setJobTitle("Software Developer");
        firstUser.setCompany("Xworkz Technologies");

        boolean firstAccount = linkedIn.createAccount(firstUser);
        System.out.println("First account created : " + firstAccount);
        linkedIn.getAccountDetails();

        LinkedInAccount secondUser = new LinkedInAccount();
        secondUser.setUserId(2);
        secondUser.setFullName("Prasad M S");
        secondUser.setEmail("prasad02@gmail.com");
        secondUser.setPassword("Prasad@902");
        secondUser.setJobTitle("Project Manager");
        secondUser.setCompany("Infosys");

        boolean secondAccount = linkedIn.createAccount(secondUser);
        System.out.println("Second account created : " + secondAccount);
        linkedIn.getAccountDetails();

        LinkedInAccount thirdUser = new LinkedInAccount();
        thirdUser.setUserId(3);
        thirdUser.setFullName("Anusha K");
        thirdUser.setEmail("anusha903@gmail.com");
        thirdUser.setPassword("Anusha@903");
        thirdUser.setJobTitle("UI/UX Designer");
        thirdUser.setCompany("Accenture");

        boolean thirdAccount = linkedIn.createAccount(thirdUser);
        System.out.println("Third account created : " + thirdAccount);
        linkedIn.getAccountDetails();

        LinkedInAccount fourthUser = new LinkedInAccount();
        fourthUser.setUserId(4);
        fourthUser.setFullName("Kiran R");
        fourthUser.setEmail("kiran904@gmail.com");
        fourthUser.setPassword("Kiran@904");
        fourthUser.setJobTitle("DevOps Engineer");
        fourthUser.setCompany("TCS");

        boolean fourthAccount = linkedIn.createAccount(fourthUser);
        System.out.println("Fourth account created : " + fourthAccount);
        linkedIn.getAccountDetails();

        LinkedInAccount fifthUser = new LinkedInAccount();
        fifthUser.setUserId(5);
        fifthUser.setFullName("Sneha P");
        fifthUser.setEmail("sneha905@gmail.com");
        fifthUser.setPassword("Sneha@905");
        fifthUser.setJobTitle("Data Analyst");
        fifthUser.setCompany("Wipro");

        boolean fifthAccount = linkedIn.createAccount(fifthUser);
        System.out.println("Fifth account created : " + fifthAccount);
        linkedIn.getAccountDetails();
    }
}