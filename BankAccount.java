class BankAccount{

	double balance;
	
	public double getBalance(){
		return balance;
	}
	
	public void creditDetails(double amount){
		balance = balance + amount;
	}
	
	public void debitDetails(double amount){
		balance = balance - amount;
	}
}