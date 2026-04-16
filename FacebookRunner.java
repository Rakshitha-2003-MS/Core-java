class FacebookRunner{
     
	 public static void main(String[] account){
	    System.out.println("----Main Started----");
		 
		Facebook facebook = new Facebook();
		 
		UserAccount firstUser = new UserAccount();
		firstUser.setUserId(1);
		firstUser.setFirstName("Rakshitha");
		firstUser.setSurName("M S");
		firstUser.setDob("10-01-2004");
		firstUser.setEmail("rakshithams106@gmail.com");
		firstUser.setPassword("Rakshitha@2004");
		firstUser.setGender("Female");
		
		boolean userOne = facebook.createAccount(firstUser);
		System.out.println(userOne);

		UserAccount secondUser = new UserAccount();
		secondUser.setUserId(2);
		secondUser.setFirstName("Prasad");
		secondUser.setSurName("M S");
		secondUser.setDob("10-01-2004");
		secondUser.setEmail("rakshithams113@gmail.com");
		secondUser.setPassword("Prasad@2001");
		secondUser.setGender("Male");
			 
		boolean userTwo = facebook.createAccount(secondUser);
		System.out.println(userTwo);
			 
		UserAccount thirdUser = new UserAccount();
		thirdUser.setUserId(3);
		thirdUser.setFirstName("Shankar");
		thirdUser.setSurName("M D");
		thirdUser.setDob("31-01-1975");
		thirdUser.setEmail("shankarmd31@gmail.com");
		thirdUser.setPassword("Shankar$31");
		thirdUser.setGender("Male");
		
		boolean userThree = facebook.createAccount(thirdUser);
		System.out.println(userThree);
		
		
		facebook.getAccountDetails();
	
		
		System.out.println("----Main Ended----");
	 }
}