class ZomatoRunner {

    public static void main(String[] args) {
        System.out.println("Main Started");

        Zomato zomato = new Zomato();

        ZomatoAccount firstUser = new ZomatoAccount();
        firstUser.setUserId(301);
        firstUser.setUserName("Rakshitha");
        firstUser.setMobileNumber(9876543210L);
        firstUser.setEmail("rakshitha301@gmail.com");
        firstUser.setAddress("Bengaluru, Karnataka");
        firstUser.setFavoriteCuisine("Biryani");

        boolean firstAccount = zomato.createAccount(firstUser);
        System.out.println("First account created : " + firstAccount);
        zomato.getAccountDetails();

        ZomatoAccount secondUser = new ZomatoAccount();
        secondUser.setUserId(302);
        secondUser.setUserName("Prasad");
        secondUser.setMobileNumber(9988776655L);
        secondUser.setEmail("prasad302@gmail.com");
        secondUser.setAddress("Mysuru, Karnataka");
        secondUser.setFavoriteCuisine("Dosa");

        boolean secondAccount = zomato.createAccount(secondUser);
        System.out.println("Second account created : " + secondAccount);
        zomato.getAccountDetails();

        ZomatoAccount thirdUser = new ZomatoAccount();
        thirdUser.setUserId(303);
        thirdUser.setUserName("Anusha");
        thirdUser.setMobileNumber(9123456780L);
        thirdUser.setEmail("anusha303@gmail.com");
        thirdUser.setAddress("Hubballi, Karnataka");
        thirdUser.setFavoriteCuisine("Pizza");

        boolean thirdAccount = zomato.createAccount(thirdUser);
        System.out.println("Third account created : " + thirdAccount);
        zomato.getAccountDetails();

        ZomatoAccount fourthUser = new ZomatoAccount();
        fourthUser.setUserId(304);
        fourthUser.setUserName("Kiran");
        fourthUser.setMobileNumber(9012345678L);
        fourthUser.setEmail("kiran304@gmail.com");
        fourthUser.setAddress("Mangaluru, Karnataka");
        fourthUser.setFavoriteCuisine("Sea Food");

        boolean fourthAccount = zomato.createAccount(fourthUser);
        System.out.println("Fourth account created : " + fourthAccount);
        zomato.getAccountDetails();

        ZomatoAccount fifthUser = new ZomatoAccount();
        fifthUser.setUserId(305);
        fifthUser.setUserName("Sneha");
        fifthUser.setMobileNumber(9345678901L);
        fifthUser.setEmail("sneha305@gmail.com");
        fifthUser.setAddress("Shivamogga, Karnataka");
        fifthUser.setFavoriteCuisine("Chinese");

        boolean fifthAccount = zomato.createAccount(fifthUser);
        System.out.println("Fifth account created : " + fifthAccount);
        zomato.getAccountDetails();
    }
}