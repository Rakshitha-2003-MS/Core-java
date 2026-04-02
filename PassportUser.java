class PassportUser {

	private int passportId;
	private String userName;
	private String nationality;
	private String dateOfBirth;
	private String issueDate;
	private String expiryDate;
	private String placeOfIssue;

	public void setPassportId(int passportId){
		this.passportId = passportId;
	}
	public int getPassportId(){
		return this.passportId;
	}

	public void setUserName(String userName){
		this.userName = userName;
	}
	public String getUserName(){
		return this.userName;
	}

	public void setNationality(String nationality){
		this.nationality = nationality;
	}
	public String getNationality(){
		return this.nationality;
	}

	public void setDateOfBirth(String dateOfBirth){
		this.dateOfBirth = dateOfBirth;
	}
	public String getDateOfBirth(){
		return this.dateOfBirth;
	}

	public void setIssueDate(String issueDate){
		this.issueDate = issueDate;
	}
	public String getIssueDate(){
		return this.issueDate;
	}

	public void setExpiryDate(String expiryDate){
		this.expiryDate = expiryDate;
	}
	public String getExpiryDate(){
		return this.expiryDate;
	}

	public void setPlaceOfIssue(String placeOfIssue){
		this.placeOfIssue = placeOfIssue;
	}
	public String getPlaceOfIssue(){
		return this.placeOfIssue;
	}
}