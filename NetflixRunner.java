class NetflixRunner {

    public static void main(String[] args) {
        System.out.println("Main Started");

        Netflix netflix = new Netflix();

        NetflixAccount firstUser = new NetflixAccount();
        firstUser.setUserId(11);
        firstUser.setUserName("Rakshitha");
        firstUser.setEmail("rakshitha11@gmail.com");
        firstUser.setPassword("Rakshi@111");
        firstUser.setPlan("Premium");
        firstUser.setMobileNumber(9876543210L);

        boolean firstAccount = netflix.createAccount(firstUser);
        System.out.println("First account created : " + firstAccount);
        netflix.getAccountDetails();

        NetflixAccount secondUser = new NetflixAccount();
        secondUser.setUserId(12);
        secondUser.setUserName("Prasad");
        secondUser.setEmail("prasad12@gmail.com");
        secondUser.setPassword("Prasad@222");
        secondUser.setPlan("Standard");
        secondUser.setMobileNumber(9988776655L);

        boolean secondAccount = netflix.createAccount(secondUser);
        System.out.println("Second account created : " + secondAccount);
        netflix.getAccountDetails();

        NetflixAccount thirdUser = new NetflixAccount();
        thirdUser.setUserId(13);
        thirdUser.setUserName("Anusha");
        thirdUser.setEmail("anusha13@gmail.com");
        thirdUser.setPassword("Anusha@333");
        thirdUser.setPlan("Basic");
        thirdUser.setMobileNumber(9123456780L);

        boolean thirdAccount = netflix.createAccount(thirdUser);
        System.out.println("Third account created : " + thirdAccount);
        netflix.getAccountDetails();

        NetflixAccount fourthUser = new NetflixAccount();
        fourthUser.setUserId(14);
        fourthUser.setUserName("Kiran");
        fourthUser.setEmail("kiran14@gmail.com");
        fourthUser.setPassword("Kiran@444");
        fourthUser.setPlan("Premium");
        fourthUser.setMobileNumber(9012345678L);

        boolean fourthAccount = netflix.createAccount(fourthUser);
        System.out.println("Fourth account created : " + fourthAccount);
        netflix.getAccountDetails();

        NetflixAccount fifthUser = new NetflixAccount();
        fifthUser.setUserId(15);
        fifthUser.setUserName("Sneha");
        fifthUser.setEmail("sneha15@gmail.com");
        fifthUser.setPassword("Sneha@555");
        fifthUser.setPlan("Mobile");
        fifthUser.setMobileNumber(9345678901L);

        boolean fifthAccount = netflix.createAccount(fifthUser);
        System.out.println("Fifth account created : " + fifthAccount);
        netflix.getAccountDetails();
    }
}