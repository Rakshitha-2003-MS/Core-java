class AmazonRunner {

    public static void main(String[] args) {
        System.out.println("Main Started");

        Amazon amazon = new Amazon();
		
		
		AmazonUserAccount account = new AmazonUserAccount();
		System.out.println("Inside main");
		System.out.println(account);
		
		account.userId = 1;
		
		amazon.createAccount(account);
		
		amazon.getAccountDetails();
		
		System.out.println("Main Ended");

  
    }
}