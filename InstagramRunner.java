class InstagramRunner {

    public static void main(String[] args) {
        System.out.println("Main Started");

        Instagram instagram = new Instagram();

        InstagramAccount firstUser = new InstagramAccount();
        firstUser.setUserId(601);
        firstUser.setUserName("rakshitha_ms");
        firstUser.setEmail("rakshitha601@gmail.com");
        firstUser.setPassword("Rakshi@601");
        firstUser.setBio("Java learner and Marvel fan");
        firstUser.setMobileNumber(9876543210L);

        boolean firstAccount = instagram.createAccount(firstUser);
        System.out.println("First account created : " + firstAccount);
        instagram.getAccountDetails();

        InstagramAccount secondUser = new InstagramAccount();
        secondUser.setUserId(602);
        secondUser.setUserName("prasad_official");
        secondUser.setEmail("prasad602@gmail.com");
        secondUser.setPassword("Prasad@602");
        secondUser.setBio("Music lover and traveler");
        secondUser.setMobileNumber(9988776655L);

        boolean secondAccount = instagram.createAccount(secondUser);
        System.out.println("Second account created : " + secondAccount);
        instagram.getAccountDetails();

        InstagramAccount thirdUser = new InstagramAccount();
        thirdUser.setUserId(603);
        thirdUser.setUserName("anusha_creates");
        thirdUser.setEmail("anusha603@gmail.com");
        thirdUser.setPassword("Anusha@603");
        thirdUser.setBio("Designer and foodie");
        thirdUser.setMobileNumber(9123456780L);

        boolean thirdAccount = instagram.createAccount(thirdUser);
        System.out.println("Third account created : " + thirdAccount);
        instagram.getAccountDetails();

        InstagramAccount fourthUser = new InstagramAccount();
        fourthUser.setUserId(604);
        fourthUser.setUserName("kiran_clicks");
        fourthUser.setEmail("kiran604@gmail.com");
        fourthUser.setPassword("Kiran@604");
        fourthUser.setBio("Photography and reels creator");
        fourthUser.setMobileNumber(9012345678L);

        boolean fourthAccount = instagram.createAccount(fourthUser);
        System.out.println("Fourth account created : " + fourthAccount);
        instagram.getAccountDetails();

        InstagramAccount fifthUser = new InstagramAccount();
        fifthUser.setUserId(605);
        fifthUser.setUserName("sneha_world");
        fifthUser.setEmail("sneha605@gmail.com");
        fifthUser.setPassword("Sneha@605");
        fifthUser.setBio("Fashion, dance and lifestyle");
        fifthUser.setMobileNumber(9345678901L);

        boolean fifthAccount = instagram.createAccount(fifthUser);
        System.out.println("Fifth account created : " + fifthAccount);
        instagram.getAccountDetails();
    }
}