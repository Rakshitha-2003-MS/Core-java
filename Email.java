class Email {

    EmailAccount emailAccount;

    public boolean createAccount(EmailAccount emailAccount) {
        boolean isAccountCreated = false;

        boolean isUserIdValid = false;
        boolean isUserNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isRecoveryEmailValid = false;
        boolean isPhoneValid = false;

        int userId = emailAccount.getUserId();
        if (userId > 0) {
            isUserIdValid = true;
        } else {
            System.out.println("User ID not valid");
        }

        String userName = emailAccount.getUserName();
        if (userName != null && !userName.isEmpty()) {
            isUserNameValid = true;
        } else {
            System.out.println("User name not valid");
        }

        String email = emailAccount.getEmail();
        if (email != null && !email.isEmpty()) {
            isEmailValid = true;
        } else {
            System.out.println("Email not valid");
        }

        String password = emailAccount.getPassword();
        if (password != null && !password.isEmpty()) {
            isPasswordValid = true;
        } else {
            System.out.println("Password not valid");
        }

        String recoveryEmail = emailAccount.getRecoveryEmail();
        if (recoveryEmail != null && !recoveryEmail.isEmpty()) {
            isRecoveryEmailValid = true;
        } else {
            System.out.println("Recovery email not valid");
        }

        long phone = emailAccount.getPhone();
        if (phone > 0) {
            isPhoneValid = true;
        } else {
            System.out.println("Phone number not valid");
        }

        if (isUserIdValid && isUserNameValid && isEmailValid && isPasswordValid 
            && isRecoveryEmailValid && isPhoneValid) {
            this.emailAccount = emailAccount;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getAccountDetails() {
        if (emailAccount != null) {
            System.out.println("Fetching Email Account Details............");
            System.out.println("User ID is : " + emailAccount.getUserId());
            System.out.println("User Name is : " + emailAccount.getUserName());
            System.out.println("Email is : " + emailAccount.getEmail());
            System.out.println("Password is : " + emailAccount.getPassword());
            System.out.println("Recovery Email is : " + emailAccount.getRecoveryEmail());
            System.out.println("Phone is : " + emailAccount.getPhone());
        } else {
            System.out.println("No Email account created");
        }
    }
}