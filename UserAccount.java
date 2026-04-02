class UserAccount {

	private int userId;
	private String userName;
	private String email;
	private String password;
	private String phoneNumber;
	private String address;
	private String accountCreatedDate;

	public void setUserId(int userId){
		this.userId = userId;
	}
	public int getUserId(){
		return this.userId;
	}

	public void setUserName(String userName){
		this.userName = userName;
	}
	public String getUserName(){
		return this.userName;
	}

	public void setUserEmail(String email){
		this.email = email;
	}
	public String getUserEmail(){
		return this.email;
	}

	public void setUserPassword(String password){
		this.password = password;
	}
	public String getUserPassword(){
		return this.password;
	}

	public void setUserPhoneNumber(String phoneNumber){
		this.phoneNumber = phoneNumber;
	}
	public String getUserPhoneNumber(){
		return this.phoneNumber;
	}

	public void setUserAddress(String address){
		this.address = address;
	}
	public String getUserAddress(){
		return this.address;
	}

	public void setAccountCreatedDate(String accountCreatedDate){
		this.accountCreatedDate = accountCreatedDate;
	}
	public String getAccountCreatedDate(){
		return this.accountCreatedDate;
	}
}