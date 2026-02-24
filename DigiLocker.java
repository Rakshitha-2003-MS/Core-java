class DigiLocker {

    public static void createAccount(String fullName, long aadharNumber, long mobileNumber) {

        if(fullName != null && aadharNumber > 0 && mobileNumber > 0) {

            System.out.println("\nDigiLocker Registration - Basic");
            System.out.println("Full Name: " + fullName);
            System.out.println("Aadhar Number: " + aadharNumber);
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Account Created Successfully!");

        } else {
            System.out.println("Registration Failed! Invalid Details.");
        }
    }

    public static void createAccount(String fullName, long aadharNumber, long mobileNumber, String emailId, int securityPIN) {

        if(fullName != null && aadharNumber > 0 && mobileNumber > 0 && emailId != null && securityPIN > 0) {

            System.out.println("\nDigiLocker Registration - Full Details");
            System.out.println("Full Name: " + fullName);
            System.out.println("Aadhar Number: " + aadharNumber);
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Email ID: " + emailId);
            System.out.println("Security PIN: " + securityPIN);
            System.out.println("Account Created Successfully!");

        } else {
            System.out.println("Registration Failed! Missing Information.");
        }
    }
}