class Ajio {

    AjioAccount ajioAccount;

    public boolean createAccount(AjioAccount ajioAccount) {
        boolean isAccountCreated = false;

        boolean isUserIdValid = false;
        boolean isUserNameValid = false;
        boolean isMobileNumberValid = false;
        boolean isEmailValid = false;
        boolean isAddressValid = false;
        boolean isPreferredBrandValid = false;

        int userId = ajioAccount.getUserId();
        if (userId > 0) {
            isUserIdValid = true;
        } else {
            System.out.println("User ID not valid");
        }

        String userName = ajioAccount.getUserName();
        if (userName != null && !userName.isEmpty()) {
            isUserNameValid = true;
        } else {
            System.out.println("User name not valid");
        }

        long mobileNumber = ajioAccount.getMobileNumber();
        if (mobileNumber > 0) {
            isMobileNumberValid = true;
        } else {
            System.out.println("Mobile number not valid");
        }

        String email = ajioAccount.getEmail();
        if (email != null && !email.isEmpty()) {
            isEmailValid = true;
        } else {
            System.out.println("Email not valid");
        }

        String address = ajioAccount.getAddress();
        if (address != null && !address.isEmpty()) {
            isAddressValid = true;
        } else {
            System.out.println("Address not valid");
        }

        String preferredBrand = ajioAccount.getPreferredBrand();
        if (preferredBrand != null && !preferredBrand.isEmpty()) {
            isPreferredBrandValid = true;
        } else {
            System.out.println("Preferred brand not valid");
        }

        if (isUserIdValid && isUserNameValid && isMobileNumberValid && isEmailValid
                && isAddressValid && isPreferredBrandValid) {
            this.ajioAccount = ajioAccount;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getAccountDetails() {
        if (ajioAccount != null) {
            System.out.println("Fetching AJIO Account Details............");
            System.out.println("User ID is : " + ajioAccount.getUserId());
            System.out.println("User Name is : " + ajioAccount.getUserName());
            System.out.println("Mobile Number is : " + ajioAccount.getMobileNumber());
            System.out.println("Email is : " + ajioAccount.getEmail());
            System.out.println("Address is : " + ajioAccount.getAddress());
            System.out.println("Preferred Brand is : " + ajioAccount.getPreferredBrand());
        } else {
            System.out.println("No AJIO account created");
        }
    }
}