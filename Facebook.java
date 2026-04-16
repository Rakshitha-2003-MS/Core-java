class Facebook{
    
	UserAccount userAccounts[] = new UserAccount[3];
	int index;
	
	public boolean createAccount(UserAccount userAccount){
		boolean isAccountCreated = false;
		
		boolean isUidValid = false;
		boolean isFNameValid = false;
		boolean isSNameValid = false;
		boolean isDobValid = false;
		boolean isEidValid = false;
		boolean isPasswordValid = false;
		boolean isGenValid = false;
		
		int uId = userAccount.getUserId();
		if(uId>0){
			isUidValid = true;
		}
		
		String fName = userAccount.getFirstName();
		if(fName != null && !fName.isEmpty()){
		    isFNameValid = true ;
		}else{
			System.out.println("First name not valid");
		}
		
		String sName = userAccount.getSurName();
		if(sName != null && !sName.isEmpty()){
			isSNameValid = true;
		}else{
			System.out.println("Surname not valid");
		}
		
		String dob = userAccount.getDob();
		if(dob != null && !dob.isEmpty()){
			isDobValid = true;
		}else{
			System.out.println("Date of Birth not valid");
		}
		
		String email = userAccount.getEmail();
		if(email != null && !email.isEmpty()){
			isEidValid = true;
		}else{
			System.out.println("Email not valid");
		}
		
		String password = userAccount.getPassword();
		if(password != null && !password.isEmpty()){
			isPasswordValid = true;
		}else{
			System.out.println("Password not valid");
		}
		
		String gender = userAccount.getGender();
		if(gender != null && !gender.isEmpty()){
			isGenValid = true;
		}else{
			System.out.println("Gender not valid");
		}
		
		if(isFNameValid == true && isSNameValid == true && isDobValid == true && isEidValid == true && isPasswordValid == true && isGenValid == true){
			this.userAccounts[index++] = userAccount;
			isAccountCreated = true;
		}
		
		return isAccountCreated;
	}
	
	public void getAccountDetails(){
		
		System.out.println("Fetching Account Details...........");
		
		for(UserAccount userAccount : userAccounts){
			System.out.println("------------------------------------------");
			System.out.println("User id is : "+ userAccount.getUserId());
			System.out.println("First name is : "+ userAccount.getFirstName());
			System.out.println("Surname is : "+ userAccount.getSurName());
			System.out.println("Date of Birth is : "+ userAccount.getDob());
			System.out.println("Email ID is : "+ userAccount.getEmail());
			System.out.println("Password is : "+ userAccount.getPassword());
			System.out.println("Gender is : "+ userAccount.getGender());
			System.out.println("------------------------------------------");
		}
	}
}
