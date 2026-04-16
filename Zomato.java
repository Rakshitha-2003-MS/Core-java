class Zomato {

    ZomatoAccount zomatoAccount;

    public boolean createAccount(ZomatoAccount zomatoAccount) {
        boolean isAccountCreated = false;

        boolean isUserIdValid = false;
        boolean isUserNameValid = false;
        boolean isMobileNumberValid = false;
        boolean isEmailValid = false;
        boolean isAddressValid = false;
        boolean isFavoriteCuisineValid = false;

        int userId = zomatoAccount.getUserId();
        if (userId > 0) {
            isUserIdValid = true;
        } else {
            System.out.println("User ID not valid");
        }

        String userName = zomatoAccount.getUserName();
        if (userName != null && !userName.isEmpty()) {
            isUserNameValid = true;
        } else {
            System.out.println("User name not valid");
        }

        long mobileNumber = zomatoAccount.getMobileNumber();
        if (mobileNumber > 0) {
            isMobileNumberValid = true;
        } else {
            System.out.println("Mobile number not valid");
        }

        String email = zomatoAccount.getEmail();
        if (email != null && !email.isEmpty()) {
            isEmailValid = true;
        } else {
            System.out.println("Email not valid");
        }

        String address = zomatoAccount.getAddress();
        if (address != null && !address.isEmpty()) {
            isAddressValid = true;
        } else {
            System.out.println("Address not valid");
        }

        String favoriteCuisine = zomatoAccount.getFavoriteCuisine();
        if (favoriteCuisine != null && !favoriteCuisine.isEmpty()) {
            isFavoriteCuisineValid = true;
        } else {
            System.out.println("Favorite cuisine not valid");
        }

        if (isUserIdValid && isUserNameValid && isMobileNumberValid && isEmailValid && 
            isAddressValid && isFavoriteCuisineValid) {
            this.zomatoAccount = zomatoAccount;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getAccountDetails() {
        if (zomatoAccount != null) {
            System.out.println("Fetching Zomato Account Details............");
            System.out.println("User ID is : " + zomatoAccount.getUserId());
            System.out.println("User Name is : " + zomatoAccount.getUserName());
            System.out.println("Mobile Number is : " + zomatoAccount.getMobileNumber());
            System.out.println("Email is : " + zomatoAccount.getEmail());
            System.out.println("Address is : " + zomatoAccount.getAddress());
            System.out.println("Favorite Cuisine is : " + zomatoAccount.getFavoriteCuisine());
        } else {
            System.out.println("No Zomato account created");
        }
    }
}