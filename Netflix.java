class Netflix {

    NetflixAccount netflixAccount;

    public boolean createAccount(NetflixAccount netflixAccount) {
        boolean isAccountCreated = false;

        boolean isUserIdValid = false;
        boolean isUserNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isPlanValid = false;
        boolean isMobileNumberValid = false;

        int userId = netflixAccount.getUserId();
        if (userId > 0) {
            isUserIdValid = true;
        } else {
            System.out.println("User ID not valid");
        }

        String userName = netflixAccount.getUserName();
        if (userName != null && !userName.isEmpty()) {
            isUserNameValid = true;
        } else {
            System.out.println("User name not valid");
        }

        String email = netflixAccount.getEmail();
        if (email != null && !email.isEmpty()) {
            isEmailValid = true;
        } else {
            System.out.println("Email not valid");
        }

        String password = netflixAccount.getPassword();
        if (password != null && !password.isEmpty()) {
            isPasswordValid = true;
        } else {
            System.out.println("Password not valid");
        }

        String plan = netflixAccount.getPlan();
        if (plan != null && !plan.isEmpty()) {
            isPlanValid = true;
        } else {
            System.out.println("Plan not valid");
        }

        long mobileNumber = netflixAccount.getMobileNumber();
        if (mobileNumber > 0) {
            isMobileNumberValid = true;
        } else {
            System.out.println("Mobile number not valid");
        }

        if (isUserIdValid && isUserNameValid && isEmailValid && isPasswordValid && isPlanValid && isMobileNumberValid) {
            this.netflixAccount = netflixAccount;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getAccountDetails() {
        if (netflixAccount != null) {
            System.out.println("Fetching Netflix Account Details............");
            System.out.println("User ID is : " + netflixAccount.getUserId());
            System.out.println("User Name is : " + netflixAccount.getUserName());
            System.out.println("Email is : " + netflixAccount.getEmail());
            System.out.println("Password is : " + netflixAccount.getPassword());
            System.out.println("Plan is : " + netflixAccount.getPlan());
            System.out.println("Mobile Number is : " + netflixAccount.getMobileNumber());
        } else {
            System.out.println("No Netflix account created");
        }
    }
}