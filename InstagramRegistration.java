class InstagramRegistration {

    public static void main(String[] instagram) {

        registerUser("rakshi_07", "rakshi@gmail.com", "Rakshi@123");

        registerUser("rakshi_07", "rakshi@gmail.com", "Rakshi@123", 7411254225L);
    }

    public static void registerUser(String username, String email, String password) {

        if(username != null && email != null && password != null) {

            System.out.println("\nInstagram Registration - Basic");
            System.out.println("Username: " + username);
            System.out.println("Email: " + email);
            System.out.println("Password: " + password);
            System.out.println("Account Created Successfully!");

        } else {
            System.out.println("Registration Failed! Missing Details.");
        }
    }

    public static void registerUser(String username, String email, String password, long mobileNumber) {

        if(username != null && email != null && password != null && mobileNumber!= 0) {
            System.out.println("\nInstagram Registration - With Mobile Number");
            System.out.println("Username: " + username);
            System.out.println("Email: " + email);
            System.out.println("Password: " + password);
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Account Created Successfully!");

        } else {
            System.out.println("Registration Failed! Invalid Details.");
        }
    }
}