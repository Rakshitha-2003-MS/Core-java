class EmailRunner {

    public static void main(String[] args) {
        System.out.println("Main Started");

        Email emailService = new Email();

        EmailAccount firstUser = new EmailAccount();
        firstUser.setUserId(801);
        firstUser.setUserName("Rakshitha");
        firstUser.setEmail("rakshitha801@gmail.com");
        firstUser.setPassword("Rakshi@801");
        firstUser.setRecoveryEmail("rakshitha.backup@gmail.com");
        firstUser.setPhone(9876543210L);

        boolean firstAccount = emailService.createAccount(firstUser);
        System.out.println("First account created : " + firstAccount);
        emailService.getAccountDetails();

        EmailAccount secondUser = new EmailAccount();
        secondUser.setUserId(802);
        secondUser.setUserName("Prasad");
        secondUser.setEmail("prasad802@yahoo.com");
        secondUser.setPassword("Prasad@802");
        secondUser.setRecoveryEmail("prasad.family@gmail.com");
        secondUser.setPhone(9988776655L);

        boolean secondAccount = emailService.createAccount(secondUser);
        System.out.println("Second account created : " + secondAccount);
        emailService.getAccountDetails();

        EmailAccount thirdUser = new EmailAccount();
        thirdUser.setUserId(803);
        thirdUser.setUserName("Anusha");
        thirdUser.setEmail("anusha803@outlook.com");
        thirdUser.setPassword("Anusha@803");
        thirdUser.setRecoveryEmail("anusha.work@gmail.com");
        thirdUser.setPhone(9123456780L);

        boolean thirdAccount = emailService.createAccount(thirdUser);
        System.out.println("Third account created : " + thirdAccount);
        emailService.getAccountDetails();

        EmailAccount fourthUser = new EmailAccount();
        fourthUser.setUserId(804);
        fourthUser.setUserName("Kiran");
        fourthUser.setEmail("kiran804@protonmail.com");
        fourthUser.setPassword("Kiran@804");
        fourthUser.setRecoveryEmail("kiran.personal@gmail.com");
        fourthUser.setPhone(9012345678L);

        boolean fourthAccount = emailService.createAccount(fourthUser);
        System.out.println("Fourth account created : " + fourthAccount);
        emailService.getAccountDetails();

        EmailAccount fifthUser = new EmailAccount();
        fifthUser.setUserId(805);
        fifthUser.setUserName("Sneha");
        fifthUser.setEmail("sneha805@icloud.com");
        fifthUser.setPassword("Sneha@805");
        fifthUser.setRecoveryEmail("sneha.spare@gmail.com");
        fifthUser.setPhone(9345678901L);

        boolean fifthAccount = emailService.createAccount(fifthUser);
        System.out.println("Fifth account created : " + fifthAccount);
        emailService.getAccountDetails();
    }
}