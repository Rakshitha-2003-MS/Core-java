class PassportSeva {

    public static void applyPassport(String fullName, String dateOfBirth, String city,
                                     String password, String confirmPassword) {

        if(fullName != null && dateOfBirth != null && city != null
           && password != null && confirmPassword != null
           && password == confirmPassword) {

            System.out.println("\nPassport Application - Basic With Password");
            System.out.println("Full Name: " + fullName);
            System.out.println("Date Of Birth: " + dateOfBirth);
            System.out.println("City: " + city);
            System.out.println("Password Set Successfully");
            System.out.println("Application Submitted Successfully!");

        } else {
            System.out.println("Application Failed! Password Mismatch or Missing Details.");
        }
    }

    public static void applyPassport(String fullName, String dateOfBirth, String city,
                                     long aadharNumber, long mobileNumber,
                                     String password, String confirmPassword) {

        if(fullName != null && dateOfBirth != null && city != null
           && aadharNumber > 0 && mobileNumber > 0
           && password != null && confirmPassword != null
           && password == confirmPassword) {

            System.out.println("\nPassport Application - Full Details");
            System.out.println("Full Name: " + fullName);
            System.out.println("Date Of Birth: " + dateOfBirth);
            System.out.println("City: " + city);
            System.out.println("Aadhar Number: " + aadharNumber);
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Password Set Successfully");
            System.out.println("Application Submitted Successfully!");

        } else {
            System.out.println("Application Failed! Invalid Information or Password Mismatch.");
        }
    }
}