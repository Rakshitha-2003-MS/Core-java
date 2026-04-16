class DigiLockerRunner {

    public static void main(String[] args) {
        System.out.println("Main Started");

        DigiLocker digiLocker = new DigiLocker();

        DigiLockerAccount firstUser = new DigiLockerAccount();
        firstUser.setUserId(501);
        firstUser.setAadhaarNumber(123456789012L);
        firstUser.setMobileNumber(9876543210L);
        firstUser.setPanNumber("ABCDE1234F");
        firstUser.setEmail("rakshitha501@gmail.com");
        firstUser.setDocumentType("Driving License");

        boolean firstAccount = digiLocker.createAccount(firstUser);
        System.out.println("First account created : " + firstAccount);
        digiLocker.getAccountDetails();

        DigiLockerAccount secondUser = new DigiLockerAccount();
        secondUser.setUserId(502);
        secondUser.setAadhaarNumber(234567890123L);
        secondUser.setMobileNumber(9988776655L);
        secondUser.setPanNumber("FGHIJ5678K");
        secondUser.setEmail("prasad502@gmail.com");
        secondUser.setDocumentType("PAN Card");

        boolean secondAccount = digiLocker.createAccount(secondUser);
        System.out.println("Second account created : " + secondAccount);
        digiLocker.getAccountDetails();

        DigiLockerAccount thirdUser = new DigiLockerAccount();
        thirdUser.setUserId(503);
        thirdUser.setAadhaarNumber(345678901234L);
        thirdUser.setMobileNumber(9123456780L);
        thirdUser.setPanNumber("KLMNO9012P");
        thirdUser.setEmail("anusha503@gmail.com");
        thirdUser.setDocumentType("Degree Certificate");

        boolean thirdAccount = digiLocker.createAccount(thirdUser);
        System.out.println("Third account created : " + thirdAccount);
        digiLocker.getAccountDetails();

        DigiLockerAccount fourthUser = new DigiLockerAccount();
        fourthUser.setUserId(504);
        fourthUser.setAadhaarNumber(456789012345L);
        fourthUser.setMobileNumber(9012345678L);
        fourthUser.setPanNumber("QRSTU3456V");
        fourthUser.setEmail("kiran504@gmail.com");
        fourthUser.setDocumentType("Birth Certificate");

        boolean fourthAccount = digiLocker.createAccount(fourthUser);
        System.out.println("Fourth account created : " + fourthAccount);
        digiLocker.getAccountDetails();

        DigiLockerAccount fifthUser = new DigiLockerAccount();
        fifthUser.setUserId(505);
        fifthUser.setAadhaarNumber(567890123456L);
        fifthUser.setMobileNumber(9345678901L);
        fifthUser.setPanNumber("WXYZAB7890C");
        fifthUser.setEmail("sneha505@gmail.com");
        fifthUser.setDocumentType("Aadhaar Card");

        boolean fifthAccount = digiLocker.createAccount(fifthUser);
        System.out.println("Fifth account created : " + fifthAccount);
        digiLocker.getAccountDetails();
    }
}