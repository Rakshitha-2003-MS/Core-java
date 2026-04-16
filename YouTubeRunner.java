class YouTubeRunner {

    public static void main(String[] args) {
        System.out.println("Main Started");

        YouTube youTube = new YouTube();

        YouTubeAccount firstUser = new YouTubeAccount();
        firstUser.setUserId(701);
        firstUser.setChannelName("Rakshitha Tech");
        firstUser.setEmail("rakshitha701@gmail.com");
        firstUser.setPassword("Rakshi@701");
        firstUser.setDescription("Java programming tutorials and coding practice");
        firstUser.setSubscriberCount(1200);

        boolean firstAccount = youTube.createAccount(firstUser);
        System.out.println("First account created : " + firstAccount);
        youTube.getAccountDetails();

        YouTubeAccount secondUser = new YouTubeAccount();
        secondUser.setUserId(702);
        secondUser.setChannelName("Prasad Music Zone");
        secondUser.setEmail("prasad702@gmail.com");
        secondUser.setPassword("Prasad@702");
        secondUser.setDescription("Music covers and instrumental videos");
        secondUser.setSubscriberCount(850);

        boolean secondAccount = youTube.createAccount(secondUser);
        System.out.println("Second account created : " + secondAccount);
        youTube.getAccountDetails();

        YouTubeAccount thirdUser = new YouTubeAccount();
        thirdUser.setUserId(703);
        thirdUser.setChannelName("Anusha Designs");
        thirdUser.setEmail("anusha703@gmail.com");
        thirdUser.setPassword("Anusha@703");
        thirdUser.setDescription("Creative design ideas and art videos");
        thirdUser.setSubscriberCount(640);

        boolean thirdAccount = youTube.createAccount(thirdUser);
        System.out.println("Third account created : " + thirdAccount);
        youTube.getAccountDetails();

        YouTubeAccount fourthUser = new YouTubeAccount();
        fourthUser.setUserId(704);
        fourthUser.setChannelName("Kiran Photography");
        fourthUser.setEmail("kiran704@gmail.com");
        fourthUser.setPassword("Kiran@704");
        fourthUser.setDescription("Photography tips, camera reviews and editing");
        fourthUser.setSubscriberCount(2100);

        boolean fourthAccount = youTube.createAccount(fourthUser);
        System.out.println("Fourth account created : " + fourthAccount);
        youTube.getAccountDetails();

        YouTubeAccount fifthUser = new YouTubeAccount();
        fifthUser.setUserId(705);
        fifthUser.setChannelName("Sneha Lifestyle");
        fifthUser.setEmail("sneha705@gmail.com");
        fifthUser.setPassword("Sneha@705");
        fifthUser.setDescription("Fashion, lifestyle and daily vlog content");
        fifthUser.setSubscriberCount(970);

        boolean fifthAccount = youTube.createAccount(fifthUser);
        System.out.println("Fifth account created : " + fifthAccount);
        youTube.getAccountDetails();
    }
}