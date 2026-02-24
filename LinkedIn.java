class LinkedIn {

    public static void register(String fullName, String email,
                                String password, String confirmPassword) {

        if(fullName != null && email != null
           && password != null && confirmPassword != null
           && password == confirmPassword) {

            System.out.println("\nLinkedIn Registration - Basic");
            System.out.println("Full Name: " + fullName);
            System.out.println("Email: " + email);
            System.out.println("Password Set Successfully");
            System.out.println("Account Created Successfully!");

        } else {
            System.out.println("Registration Failed! Password Mismatch or Missing Details.");
        }
    }

    public static void register(String fullName, String email,
                                String jobTitle, String company,
                                String password, String confirmPassword) {

        if(fullName != null && email != null
           && jobTitle != null && company != null
           && password != null && confirmPassword != null
           && password == confirmPassword) {

            System.out.println("\nLinkedIn Registration - Professional Details");
            System.out.println("Full Name: " + fullName);
            System.out.println("Email: " + email);
            System.out.println("Job Title: " + jobTitle);
            System.out.println("Company: " + company);
            System.out.println("Password Set Successfully");
            System.out.println("Account Created Successfully!");

        } else {
            System.out.println("Registration Failed! Invalid Information.");
        }
    }
}