class WhatsApp {

    public static void register(String name, long mobileNumber,
                                String password, String confirmPassword) {

        if(name != null && mobileNumber > 0
           && password != null && confirmPassword != null
           && password == confirmPassword) {

            System.out.println("\nWhatsApp Registration - Basic");
            System.out.println("Name: " + name);
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Password Set Successfully");
            System.out.println("Account Created Successfully!");

        } else {
            System.out.println("Registration Failed! Invalid Details or Password Mismatch.");
        }
    }

    public static void register(String name, long mobileNumber,
                                String status,
                                String password, String confirmPassword) {

        if(name != null && mobileNumber > 0 && status != null
           && password != null && confirmPassword != null
           && password == confirmPassword) {

            System.out.println("\nWhatsApp Registration - With Status");
            System.out.println("Name: " + name);
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Status: " + status);
            System.out.println("Password Set Successfully");
            System.out.println("Account Created Successfully!");

        } else {
            System.out.println("Registration Failed! Invalid Information.");
        }
    }
}