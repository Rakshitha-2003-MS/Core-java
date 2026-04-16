class AjioRunner {

    public static void main(String[] args) {
        System.out.println("Main Started");

        Ajio ajio = new Ajio();

        AjioAccount firstUser = new AjioAccount();
        firstUser.setUserId(401);
        firstUser.setUserName("Rakshitha");
        firstUser.setMobileNumber(9876543210L);
        firstUser.setEmail("rakshitha401@gmail.com");
        firstUser.setAddress("Bengaluru, Karnataka");
        firstUser.setPreferredBrand("Nike");

        boolean firstAccount = ajio.createAccount(firstUser);
        System.out.println("First account created : " + firstAccount);
        ajio.getAccountDetails();

        AjioAccount secondUser = new AjioAccount();
        secondUser.setUserId(402);
        secondUser.setUserName("Prasad");
        secondUser.setMobileNumber(9988776655L);
        secondUser.setEmail("prasad402@gmail.com");
        secondUser.setAddress("Mysuru, Karnataka");
        secondUser.setPreferredBrand("Puma");

        boolean secondAccount = ajio.createAccount(secondUser);
        System.out.println("Second account created : " + secondAccount);
        ajio.getAccountDetails();

        AjioAccount thirdUser = new AjioAccount();
        thirdUser.setUserId(403);
        thirdUser.setUserName("Anusha");
        thirdUser.setMobileNumber(9123456780L);
        thirdUser.setEmail("anusha403@gmail.com");
        thirdUser.setAddress("Hubballi, Karnataka");
        thirdUser.setPreferredBrand("Adidas");

        boolean thirdAccount = ajio.createAccount(thirdUser);
        System.out.println("Third account created : " + thirdAccount);
        ajio.getAccountDetails();

        AjioAccount fourthUser = new AjioAccount();
        fourthUser.setUserId(404);
        fourthUser.setUserName("Kiran");
        fourthUser.setMobileNumber(9012345678L);
        fourthUser.setEmail("kiran404@gmail.com");
        fourthUser.setAddress("Mangaluru, Karnataka");
        fourthUser.setPreferredBrand("Levis");

        boolean fourthAccount = ajio.createAccount(fourthUser);
        System.out.println("Fourth account created : " + fourthAccount);
        ajio.getAccountDetails();

        AjioAccount fifthUser = new AjioAccount();
        fifthUser.setUserId(405);
        fifthUser.setUserName("Sneha");
        fifthUser.setMobileNumber(9345678901L);
        fifthUser.setEmail("sneha405@gmail.com");
        fifthUser.setAddress("Shivamogga, Karnataka");
        fifthUser.setPreferredBrand("Roadster");

        boolean fifthAccount = ajio.createAccount(fifthUser);
        System.out.println("Fifth account created : " + fifthAccount);
        ajio.getAccountDetails();
    }
}