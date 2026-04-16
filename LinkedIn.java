class LinkedIn {

    LinkedInAccount linkedInAccount;

    public boolean createAccount(LinkedInAccount linkedInAccount) {
        boolean isAccountCreated = false;

        boolean isUserIdValid = false;
        boolean isFullNameValid = false;
        boolean isEmailValid = false;
        boolean isPasswordValid = false;
        boolean isJobTitleValid = false;
        boolean isCompanyValid = false;

        int userId = linkedInAccount.getUserId();
        if (userId > 0) {
            isUserIdValid = true;
        } else {
            System.out.println("User ID not valid");
        }

        String fullName = linkedInAccount.getFullName();
        if (fullName != null && !fullName.isEmpty()) {
            isFullNameValid = true;
        } else {
            System.out.println("Full name not valid");
        }

        String email = linkedInAccount.getEmail();
        if (email != null && !email.isEmpty()) {
            isEmailValid = true;
        } else {
            System.out.println("Email not valid");
        }

        String password = linkedInAccount.getPassword();
        if (password != null && !password.isEmpty()) {
            isPasswordValid = true;
        } else {
            System.out.println("Password not valid");
        }

        String jobTitle = linkedInAccount.getJobTitle();
        if (jobTitle != null && !jobTitle.isEmpty()) {
            isJobTitleValid = true;
        } else {
            System.out.println("Job title not valid");
        }

        String company = linkedInAccount.getCompany();
        if (company != null && !company.isEmpty()) {
            isCompanyValid = true;
        } else {
            System.out.println("Company not valid");
        }

        if (isUserIdValid && isFullNameValid && isEmailValid && isPasswordValid 
            && isJobTitleValid && isCompanyValid) {
            this.linkedInAccount = linkedInAccount;
            isAccountCreated = true;
        }

        return isAccountCreated;
    }

    public void getAccountDetails() {
        if (linkedInAccount != null) {
            System.out.println("Fetching LinkedIn Account Details............");
            System.out.println("User ID is : " + linkedInAccount.getUserId());
            System.out.println("Full Name is : " + linkedInAccount.getFullName());
            System.out.println("Email is : " + linkedInAccount.getEmail());
            System.out.println("Password is : " + linkedInAccount.getPassword());
            System.out.println("Job Title is : " + linkedInAccount.getJobTitle());
            System.out.println("Company is : " + linkedInAccount.getCompany());
        } else {
            System.out.println("No LinkedIn account created");
        }
    }
}