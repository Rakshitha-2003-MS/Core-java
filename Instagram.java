class Instagram {

    InstagramAccount instagramAccount;

    public boolean createAccount(InstagramAccount instagramAccount) {
        boolean isAccountCreated = false;

        boolean isUserIdValid = false;
        boolean isUserNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isBioValid = false;
        boolean isMobileNumberValid = false;

        int userId = instagramAccount.getUserId();
        if (userId > 0) {
            isUserIdValid = true;
        } else {
            System.out.println("User ID not valid");
        }

        String userName = instagramAccount.getUserName();
        if (userName != null && !userName.isEmpty()) {
            isUserNameValid = true;
        } else {
            System.out.println("User name not valid");
        }

        String email = instagramAccount.getEmail();
        if (email != null && !email.isEmpty()) {
            isEmailValid = true;
        } else {
            System.out.println("Email not valid");
        }

        String password = instagramAccount.getPassword();
        if (password != null && !password.isEmpty()) {
            isPasswordValid = true;
        } else {
            System.out.println("Password not valid");
        }

        String bio = instagramAccount.getBio();
        if (bio != null && !bio.isEmpty()) {
            isBioValid = true;
        } else {
            System.out.println("Bio not valid");
        }

        long mobileNumber = instagramAccount.getMobileNumber();
        if (mobileNumber > 0) {
            isMobileNumberValid = true;
        } else {
            System.out.println("Mobile number not valid");
        }

        if (isUserIdValid && isUserNameValid && isEmailValid && isPasswordValid 
                && isBioValid && isMobileNumberValid) {
            this.instagramAccount = instagramAccount;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getAccountDetails() {
        if (instagramAccount != null) {
            System.out.println("Fetching Instagram Account Details............");
            System.out.println("User ID is : " + instagramAccount.getUserId());
            System.out.println("User Name is : " + instagramAccount.getUserName());
            System.out.println("Email is : " + instagramAccount.getEmail());
            System.out.println("Password is : " + instagramAccount.getPassword());
            System.out.println("Bio is : " + instagramAccount.getBio());
            System.out.println("Mobile Number is : " + instagramAccount.getMobileNumber());
        } else {
            System.out.println("No Instagram account created");
        }
    }
}