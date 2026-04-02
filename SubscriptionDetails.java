class SubscriptionDetails{
	
	private int subscriptionId;
	private String planName;
	private double cost;
	private String billingFrequency;
	private String nextRenewalDate;
	private String paymentMethod;
	
	public void setSubscriptionId(int subscriptionId){
		this.subscriptionId = subscriptionId;
	}
	public int getSubscriptionId(){
		return this.subscriptionId;
	}
	
	public void setPlanName(String planName){
		this.planName = planName;
	}
	public String getPlanName(){
		return this.planName;
	}
	
	public void setCost(double cost){
		this.cost = cost;
	}
	public double getCost(){
		return this.cost;
	}
	
	public void setBillingFrequency(String billingFrequency){
		this.billingFrequency = billingFrequency;
	}
	public String getBillingFrequency(){
		return this.billingFrequency;
	}
	
	public void setNextRenewalDate(String nextRenewalDate){
		this.nextRenewalDate = nextRenewalDate;
	}
	public String getNextRenewalDate(){
		return this.nextRenewalDate;
	}
	
	public void setPaymentMethod(String paymentMethod){
		this.paymentMethod = paymentMethod;
	}
	public String getPaymentMethod(){
		return this.paymentMethod;
	}
}
	
	