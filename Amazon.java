class Amazon {

    AmazonUserAccount account;

    public boolean createAccount(AmazonUserAccount account) {
		
        //boolean isAccountCreated = false;
		
		System.out.println("Inside create account");
		System.out.println(account);
		
		
		System.out.println("reference variable");
		System.out.println(this.account);
		
		this.account = account;
		
		
		//isAccountCreated = true;
		
        return true;
    }

    public void getAccountDetails() {
		
		System.out.println("The amazon user id is : " + this.account.userId);
		System.out.println("The amazon user name is : " + this.account.name);
		System.out.println("The amazon user email is : " + this.account.email);
		System.out.println("The amazon user password is : " + this.account.password);
		System.out.println("The amazon user phone number is : " + this.account.phoneNumber);
		System.out.println("The amazon user address is : " + this.account.address);
		 
    }
}