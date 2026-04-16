class YouTube {

    YouTubeAccount youTubeAccount;

    public boolean createAccount(YouTubeAccount youTubeAccount) {
        boolean isAccountCreated = false;

        boolean isUserIdValid = false;
        boolean isChannelNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isDescriptionValid = false;
        boolean isSubscriberCountValid = false;

        int userId = youTubeAccount.getUserId();
        if (userId > 0) {
            isUserIdValid = true;
        } else {
            System.out.println("User ID not valid");
        }

        String channelName = youTubeAccount.getChannelName();
        if (channelName != null && !channelName.isEmpty()) {
            isChannelNameValid = true;
        } else {
            System.out.println("Channel name not valid");
        }

        String email = youTubeAccount.getEmail();
        if (email != null && !email.isEmpty()) {
            isEmailValid = true;
        } else {
            System.out.println("Email not valid");
        }

        String password = youTubeAccount.getPassword();
        if (password != null && !password.isEmpty()) {
            isPasswordValid = true;
        } else {
            System.out.println("Password not valid");
        }

        String description = youTubeAccount.getDescription();
        if (description != null && !description.isEmpty()) {
            isDescriptionValid = true;
        } else {
            System.out.println("Description not valid");
        }

        int subscriberCount = youTubeAccount.getSubscriberCount();
        if (subscriberCount >= 0) {
            isSubscriberCountValid = true;
        } else {
            System.out.println("Subscriber count not valid");
        }

        if (isUserIdValid && isChannelNameValid && isEmailValid && isPasswordValid
                && isDescriptionValid && isSubscriberCountValid) {
            this.youTubeAccount = youTubeAccount;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getAccountDetails() {
        if (youTubeAccount != null) {
            System.out.println("Fetching YouTube Account Details............");
            System.out.println("User ID is : " + youTubeAccount.getUserId());
            System.out.println("Channel Name is : " + youTubeAccount.getChannelName());
            System.out.println("Email is : " + youTubeAccount.getEmail());
            System.out.println("Password is : " + youTubeAccount.getPassword());
            System.out.println("Description is : " + youTubeAccount.getDescription());
            System.out.println("Subscriber Count is : " + youTubeAccount.getSubscriberCount());
        } else {
            System.out.println("No YouTube account created");
        }
    }
}