class MobileBillRunner {
	public static void main(String[] aitelThanks){
		
		//ClassName referencename(anyThing) = new(kayword) ClassName();          ClassName() --> constructor
		
		MobileBill firstBill = new MobileBill();         //object creation
		
		firstBill.billId = 1;
		int billId = firstBill.billId;
		
		firstBill.billAmount = 299.00;
        double billAmount = firstBill.billAmount;

        firstBill.billInvoiceNumber = "R234hvgj34";
        String invoiceNumber = firstBill.billInvoiceNumber;

        firstBill.billIssueDate = "02-03-2026";
        String issueDate = firstBill.billIssueDate;

        firstBill.billDueDate = "28-03-2026";
        String dueDate = firstBill.billDueDate;

        firstBill.isBillOverDue = true;
        boolean isOverDue = firstBill.isBillOverDue;

        firstBill.isBillLatest = true;
        boolean isLatest = firstBill.isBillLatest;

        firstBill.isFinalBill = false;
        boolean isFinal = firstBill.isFinalBill;

        // Printing statements
        System.out.println("The bill id is: " + billId);
        System.out.println("The bill amount is: " + billAmount);
        System.out.println("The invoice number is: " + invoiceNumber);
        System.out.println("The issue date is: " + issueDate);
        System.out.println("The due date is: " + dueDate);
        System.out.println("Is bill overdue: " + isOverDue);
        System.out.println("Is bill latest: " + isLatest);
        System.out.println("Is final bill: " + isFinal);
		
	}
}