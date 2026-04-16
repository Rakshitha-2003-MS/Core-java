class DigiLocker {

    DigiLockerAccount digiLockerAccount;

    public boolean createAccount(DigiLockerAccount digiLockerAccount) {
        boolean isAccountCreated = false;

        boolean isUserIdValid = false;
        boolean isAadhaarValid = false;
        boolean isMobileNumberValid = false;
        boolean isPanValid = false;
        boolean isEmailValid = false;
        boolean isDocumentTypeValid = false;

        int userId = digiLockerAccount.getUserId();
        if (userId > 0) {
            isUserIdValid = true;
        } else {
            System.out.println("User ID not valid");
        }

        long aadhaar = digiLockerAccount.getAadhaarNumber();
        if (aadhaar > 0) {
            isAadhaarValid = true;
        } else {
            System.out.println("Aadhaar number not valid");
        }

        long mobileNumber = digiLockerAccount.getMobileNumber();
        if (mobileNumber > 0) {
            isMobileNumberValid = true;
        } else {
            System.out.println("Mobile number not valid");
        }

        String pan = digiLockerAccount.getPanNumber();
        if (pan != null && !pan.isEmpty()) {
            isPanValid = true;
        } else {
            System.out.println("PAN number not valid");
        }

        String email = digiLockerAccount.getEmail();
        if (email != null && !email.isEmpty()) {
            isEmailValid = true;
        } else {
            System.out.println("Email not valid");
        }

        String documentType = digiLockerAccount.getDocumentType();
        if (documentType != null && !documentType.isEmpty()) {
            isDocumentTypeValid = true;
        } else {
            System.out.println("Document type not valid");
        }

        if (isUserIdValid && isAadhaarValid && isMobileNumberValid && isPanValid 
            && isEmailValid && isDocumentTypeValid) {
            this.digiLockerAccount = digiLockerAccount;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getAccountDetails() {
        if (digiLockerAccount != null) {
            System.out.println("Fetching DigiLocker Account Details............");
            System.out.println("User ID is : " + digiLockerAccount.getUserId());
            System.out.println("Aadhaar Number is : " + digiLockerAccount.getAadhaarNumber());
            System.out.println("Mobile Number is : " + digiLockerAccount.getMobileNumber());
            System.out.println("PAN Number is : " + digiLockerAccount.getPanNumber());
            System.out.println("Email is : " + digiLockerAccount.getEmail());
            System.out.println("Document Type is : " + digiLockerAccount.getDocumentType());
        } else {
            System.out.println("No DigiLocker account created");
        }
    }
}