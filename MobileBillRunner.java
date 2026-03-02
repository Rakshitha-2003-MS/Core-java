class MobileBillRunner {
	public static void main(String[] aitelThanks){
		
		//ClassName referencename(anyThing) = new(kayword) ClassName();          ClassName() --> constructor
		
		MobileBill firstBill = new MobileBill();
		firstBill.billId = 1;
		firstBill.billAmount = 299.00;
		firstBill.billInvoiceNumber = "R234hvgj34";
		firstBill.billIssueDate = "02-03-2026";
		firstBill.billDueDate = "28-03-2026";
		firstBill.isBillOverDue = true;
		firstBill.isBillLatest = true;
		firstBill.isFinalBill = false;
		
		System.out.println("The bill id is: " + firstBill.billId);
		System.out.println("The bill id is: " + firstBill.billAmount);
		System.out.println("The bill id is: " + firstBill.billInvoiceNumber);
		System.out.println("The bill id is: " + firstBill.billIssueDate);
		System.out.println("The bill id is: " + firstBill.billDueDate);
		System.out.println("The bill id is: " + firstBill.isBillOverDue);
		System.out.println("The bill id is: " + firstBill.isBillLatest);
		System.out.println("The bill id is: " + firstBill.isFinalBill);
		
	}
}