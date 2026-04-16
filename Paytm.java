class Paytm{

    Transaction transactions[] = new Transaction[19];
    int index;
    
    public boolean addTransaction(Transaction transaction){
        boolean isTransactionAdded = false;
        
        boolean isIdValid = false;
        boolean isMerchantValid = false;
        boolean isPaymentTypeValid = false;
        boolean isAmountValid = false;
        boolean isUpiValid = false;
        boolean isDateValid = false;
        boolean isStatusValid = false;
        
        int tId = transaction.getTransactionId();
        if(tId >= 1001 && tId <= 9999){
            isIdValid = true;
        }
        
        String merchant = transaction.getMerchantName();
        if(merchant != null && !merchant.isEmpty() && merchant.length() >= 3){
            isMerchantValid = true;
        }else{
            System.out.println("Merchant name not valid");
        }
        
        String paymentType = transaction.getPaymentType();
        if(paymentType != null && !paymentType.isEmpty() && paymentType.length() >= 2){
            isPaymentTypeValid = true;
        }else{
            System.out.println("Payment type not valid");
        }
        
        String amount = transaction.getAmount();
        if(amount != null && !amount.isEmpty() && amount.length() >= 2){
            isAmountValid = true;
        }else{
            System.out.println("Amount not valid");
        }
        
        String upi = transaction.getUpiId();
        if(upi != null && !upi.isEmpty() && upi.length() >= 5){
            isUpiValid = true;
        }else{
            System.out.println("UPI ID not valid");
        }
        
        String date = transaction.getDate();
        if(date != null && !date.isEmpty() && date.length() >= 8){
            isDateValid = true;
        }else{
            System.out.println("Date not valid");
        }
        
        String status = transaction.getStatus();
        if(status != null && !status.isEmpty() && status.length() >= 4){
            isStatusValid = true;
        }else{
            System.out.println("Status not valid");
        }
        
        if(isIdValid == true && isMerchantValid == true && isPaymentTypeValid == true && isAmountValid == true && 
           isUpiValid == true && isDateValid == true && isStatusValid == true){
            this.transactions[index++] = transaction;
            isTransactionAdded = true;
        }
        
        return isTransactionAdded;
    }
    
    public void getTransactionDetails(){
        
        System.out.println("Fetching Paytm Transaction Details...........");
        
        for(Transaction transaction : transactions){
            if(transaction != null){
                System.out.println("------------------------------------------");
                System.out.println("Transaction id is : " + transaction.getTransactionId());
                System.out.println("Merchant name is : " + transaction.getMerchantName());
                System.out.println("Payment type is : " + transaction.getPaymentType());
                System.out.println("Amount is : Rs." + transaction.getAmount());
                System.out.println("UPI id is : " + transaction.getUpiId());
                System.out.println("Date is : " + transaction.getDate());
                System.out.println("Status is : " + transaction.getStatus());
                System.out.println("------------------------------------------");
            }
        }
    }
}