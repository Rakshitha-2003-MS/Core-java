class PhonePe {

    PhonePeAccount phonePeAccount;

    public boolean createAccount(PhonePeAccount phonePeAccount) {
        boolean isAccountCreated = false;

        boolean isUserIdValid = false;
        boolean isUserNameValid = false;
        boolean isMobileNumberValid = false;
        boolean isEmailValid = false;
        boolean isUpiIdValid = false;
        boolean isBankNameValid = false;

        int userId = phonePeAccount.getUserId();
        if (userId > 0) {
            isUserIdValid = true;
        } else {
            System.out.println("User ID not valid");
        }

        String userName = phonePeAccount.getUserName();
        if (userName != null && !userName.isEmpty()) {
            isUserNameValid = true;
        } else {
            System.out.println("User name not valid");
        }

        long mobileNumber = phonePeAccount.getMobileNumber();
        if (mobileNumber > 0) {
            isMobileNumberValid = true;
        } else {
            System.out.println("Mobile number not valid");
        }

        String email = phonePeAccount.getEmail();
        if (email != null && !email.isEmpty()) {
            isEmailValid = true;
        } else {
            System.out.println("Email not valid");
        }

        String upiId = phonePeAccount.getUpiId();
        if (upiId != null && !upiId.isEmpty()) {
            isUpiIdValid = true;
        } else {
            System.out.println("UPI ID not valid");
        }

        String bankName = phonePeAccount.getBankName();
        if (bankName != null && !bankName.isEmpty()) {
            isBankNameValid = true;
        } else {
            System.out.println("Bank name not valid");
        }

        if (isUserIdValid && isUserNameValid && isMobileNumberValid && isEmailValid && isUpiIdValid && isBankNameValid) {
            this.phonePeAccount = phonePeAccount;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getAccountDetails() {
        if (phonePeAccount != null) {
            System.out.println("Fetching PhonePe Account Details............");
            System.out.println("User ID is : " + phonePeAccount.getUserId());
            System.out.println("User Name is : " + phonePeAccount.getUserName());
            System.out.println("Mobile Number is : " + phonePeAccount.getMobileNumber());
            System.out.println("Email is : " + phonePeAccount.getEmail());
            System.out.println("UPI ID is : " + phonePeAccount.getUpiId());
            System.out.println("Bank Name is : " + phonePeAccount.getBankName());
        } else {
            System.out.println("No PhonePe account created");
        }
    }
}