class PhonePeRunner {

    public static void main(String[] args) {
        System.out.println("Main Started");

        PhonePe phonePe = new PhonePe();

        PhonePeAccount firstUser = new PhonePeAccount();
        firstUser.setUserId(201);
        firstUser.setUserName("Rakshitha");
        firstUser.setMobileNumber(9876543210L);
        firstUser.setEmail("rakshitha201@gmail.com");
        firstUser.setUpiId("rakshitha201@ybl");
        firstUser.setBankName("SBI");

        boolean firstAccount = phonePe.createAccount(firstUser);
        System.out.println("First account created : " + firstAccount);
        phonePe.getAccountDetails();

        PhonePeAccount secondUser = new PhonePeAccount();
        secondUser.setUserId(202);
        secondUser.setUserName("Prasad");
        secondUser.setMobileNumber(9988776655L);
        secondUser.setEmail("prasad202@gmail.com");
        secondUser.setUpiId("prasad202@ibl");
        secondUser.setBankName("Canara Bank");

        boolean secondAccount = phonePe.createAccount(secondUser);
        System.out.println("Second account created : " + secondAccount);
        phonePe.getAccountDetails();

        PhonePeAccount thirdUser = new PhonePeAccount();
        thirdUser.setUserId(203);
        thirdUser.setUserName("Anusha");
        thirdUser.setMobileNumber(9123456780L);
        thirdUser.setEmail("anusha203@gmail.com");
        thirdUser.setUpiId("anusha203@oksbi");
        thirdUser.setBankName("HDFC Bank");

        boolean thirdAccount = phonePe.createAccount(thirdUser);
        System.out.println("Third account created : " + thirdAccount);
        phonePe.getAccountDetails();

        PhonePeAccount fourthUser = new PhonePeAccount();
        fourthUser.setUserId(204);
        fourthUser.setUserName("Kiran");
        fourthUser.setMobileNumber(9012345678L);
        fourthUser.setEmail("kiran204@gmail.com");
        fourthUser.setUpiId("kiran204@ybl");
        fourthUser.setBankName("Axis Bank");

        boolean fourthAccount = phonePe.createAccount(fourthUser);
        System.out.println("Fourth account created : " + fourthAccount);
        phonePe.getAccountDetails();

        PhonePeAccount fifthUser = new PhonePeAccount();
        fifthUser.setUserId(205);
        fifthUser.setUserName("Sneha");
        fifthUser.setMobileNumber(9345678901L);
        fifthUser.setEmail("sneha205@gmail.com");
        fifthUser.setUpiId("sneha205@paytm");
        fifthUser.setBankName("ICICI Bank");

        boolean fifthAccount = phonePe.createAccount(fifthUser);
        System.out.println("Fifth account created : " + fifthAccount);
        phonePe.getAccountDetails();
    }
}