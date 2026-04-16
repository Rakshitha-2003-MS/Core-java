class PaytmRunner {

    public static void main(String[] args) {
        System.out.println("----Main Started----");

        Paytm paytm = new Paytm();

        Transaction firstTransaction = new Transaction();
        firstTransaction.setTransactionId(1001);
        firstTransaction.setMerchantName("Myntra");
        firstTransaction.setPaymentType("UPI");
        firstTransaction.setAmount("1999");
        firstTransaction.setUpiId("akshay@paytm");
        firstTransaction.setDate("2026-04-07");
        firstTransaction.setStatus("Success");
        boolean firstAdded = paytm.addTransaction(firstTransaction);
        System.out.println(firstAdded);

        Transaction secondTransaction = new Transaction();
        secondTransaction.setTransactionId(1002);
        secondTransaction.setMerchantName("Swiggy");
        secondTransaction.setPaymentType("Wallet");
        secondTransaction.setAmount("450");
        secondTransaction.setUpiId("akshay@paytm");
        secondTransaction.setDate("2026-04-07");
        secondTransaction.setStatus("Success");
        boolean secondAdded = paytm.addTransaction(secondTransaction);
        System.out.println(secondAdded);

        Transaction thirdTransaction = new Transaction();
        thirdTransaction.setTransactionId(1003);
        thirdTransaction.setMerchantName("Amazon");
        thirdTransaction.setPaymentType("Credit Card");
        thirdTransaction.setAmount("2999");
        thirdTransaction.setUpiId("akshay@paytm");
        thirdTransaction.setDate("2026-04-07");
        thirdTransaction.setStatus("Pending");
        boolean thirdAdded = paytm.addTransaction(thirdTransaction);
        System.out.println(thirdAdded);

        Transaction fourthTransaction = new Transaction();
        fourthTransaction.setTransactionId(1004);
        fourthTransaction.setMerchantName("Zomato");
        fourthTransaction.setPaymentType("UPI");
        fourthTransaction.setAmount("320");
        fourthTransaction.setUpiId("akshay@paytm");
        fourthTransaction.setDate("2026-04-06");
        fourthTransaction.setStatus("Success");
        boolean fourthAdded = paytm.addTransaction(fourthTransaction);
        System.out.println(fourthAdded);

        Transaction fifthTransaction = new Transaction();
        fifthTransaction.setTransactionId(1005);
        fifthTransaction.setMerchantName("Flipkart");
        fifthTransaction.setPaymentType("Debit Card");
        fifthTransaction.setAmount("1599");
        fifthTransaction.setUpiId("akshay@paytm");
        fifthTransaction.setDate("2026-04-06");
        fifthTransaction.setStatus("Success");
        boolean fifthAdded = paytm.addTransaction(fifthTransaction);
        System.out.println(fifthAdded);

        Transaction sixthTransaction = new Transaction();
        sixthTransaction.setTransactionId(1006);
        sixthTransaction.setMerchantName("Uber");
        sixthTransaction.setPaymentType("Wallet");
        sixthTransaction.setAmount("280");
        sixthTransaction.setUpiId("akshay@paytm");
        sixthTransaction.setDate("2026-04-07");
        sixthTransaction.setStatus("Success");
        boolean sixthAdded = paytm.addTransaction(sixthTransaction);
        System.out.println(sixthAdded);

        Transaction seventhTransaction = new Transaction();
        seventhTransaction.setTransactionId(1007);
        seventhTransaction.setMerchantName("BigBasket");
        seventhTransaction.setPaymentType("UPI");
        seventhTransaction.setAmount("850");
        seventhTransaction.setUpiId("akshay@paytm");
        seventhTransaction.setDate("2026-04-07");
        seventhTransaction.setStatus("Success");
        boolean seventhAdded = paytm.addTransaction(seventhTransaction);
        System.out.println(seventhAdded);

        Transaction eighthTransaction = new Transaction();
        eighthTransaction.setTransactionId(1008);
        eighthTransaction.setMerchantName("BookMyShow");
        eighthTransaction.setPaymentType("Credit Card");
        eighthTransaction.setAmount("420");
        eighthTransaction.setUpiId("akshay@paytm");
        eighthTransaction.setDate("2026-04-06");
        eighthTransaction.setStatus("Success");
        boolean eighthAdded = paytm.addTransaction(eighthTransaction);
        System.out.println(eighthAdded);

        Transaction ninthTransaction = new Transaction();
        ninthTransaction.setTransactionId(1009);
        ninthTransaction.setMerchantName("Ola");
        ninthTransaction.setPaymentType("Wallet");
        ninthTransaction.setAmount("190");
        ninthTransaction.setUpiId("akshay@paytm");
        ninthTransaction.setDate("2026-04-07");
        ninthTransaction.setStatus("Success");
        boolean ninthAdded = paytm.addTransaction(ninthTransaction);
        System.out.println(ninthAdded);

        Transaction tenthTransaction = new Transaction();
        tenthTransaction.setTransactionId(1010);
        tenthTransaction.setMerchantName("Reliance Retail");
        tenthTransaction.setPaymentType("UPI");
        tenthTransaction.setAmount("1250");
        tenthTransaction.setUpiId("akshay@paytm");
        tenthTransaction.setDate("2026-04-06");
        tenthTransaction.setStatus("Success");
        boolean tenthAdded = paytm.addTransaction(tenthTransaction);
        System.out.println(tenthAdded);

        Transaction eleventhTransaction = new Transaction();
        eleventhTransaction.setTransactionId(1011);
        eleventhTransaction.setMerchantName("MakeMyTrip");
        eleventhTransaction.setPaymentType("Credit Card");
        eleventhTransaction.setAmount("5600");
        eleventhTransaction.setUpiId("akshay@paytm");
        eleventhTransaction.setDate("2026-04-05");
        eleventhTransaction.setStatus("Success");
        boolean eleventhAdded = paytm.addTransaction(eleventhTransaction);
        System.out.println(eleventhAdded);

        Transaction twelfthTransaction = new Transaction();
        twelfthTransaction.setTransactionId(1012);
        twelfthTransaction.setMerchantName("Nykaa");
        twelfthTransaction.setPaymentType("UPI");
        twelfthTransaction.setAmount("780");
        twelfthTransaction.setUpiId("akshay@paytm");
        twelfthTransaction.setDate("2026-04-07");
        twelfthTransaction.setStatus("Success");
        boolean twelfthAdded = paytm.addTransaction(twelfthTransaction);
        System.out.println(twelfthAdded);

        Transaction thirteenthTransaction = new Transaction();
        thirteenthTransaction.setTransactionId(1013);
        thirteenthTransaction.setMerchantName("Blinkit");
        thirteenthTransaction.setPaymentType("Wallet");
        thirteenthTransaction.setAmount("340");
        thirteenthTransaction.setUpiId("akshay@paytm");
        thirteenthTransaction.setDate("2026-04-07");
        thirteenthTransaction.setStatus("Success");
        boolean thirteenthAdded = paytm.addTransaction(thirteenthTransaction);
        System.out.println(thirteenthAdded);

        Transaction fourteenthTransaction = new Transaction();
        fourteenthTransaction.setTransactionId(1014);
        fourteenthTransaction.setMerchantName("IRCTC");
        fourteenthTransaction.setPaymentType("UPI");
        fourteenthTransaction.setAmount("1450");
        fourteenthTransaction.setUpiId("akshay@paytm");
        fourteenthTransaction.setDate("2026-04-06");
        fourteenthTransaction.setStatus("Success");
        boolean fourteenthAdded = paytm.addTransaction(fourteenthTransaction);
        System.out.println(fourteenthAdded);

        Transaction fifteenthTransaction = new Transaction();
        fifteenthTransaction.setTransactionId(1015);
        fifteenthTransaction.setMerchantName("Zepto");
        fifteenthTransaction.setPaymentType("Wallet");
        fifteenthTransaction.setAmount("620");
        fifteenthTransaction.setUpiId("akshay@paytm");
        fifteenthTransaction.setDate("2026-04-07");
        fifteenthTransaction.setStatus("Success");
        boolean fifteenthAdded = paytm.addTransaction(fifteenthTransaction);
        System.out.println(fifteenthAdded);

        Transaction sixteenthTransaction = new Transaction();
        sixteenthTransaction.setTransactionId(1016);
        sixteenthTransaction.setMerchantName("TataCliq");
        sixteenthTransaction.setPaymentType("Credit Card");
        sixteenthTransaction.setAmount("2399");
        sixteenthTransaction.setUpiId("akshay@paytm");
        sixteenthTransaction.setDate("2026-04-06");
        sixteenthTransaction.setStatus("Success");
        boolean sixteenthAdded = paytm.addTransaction(sixteenthTransaction);
        System.out.println(sixteenthAdded);

        Transaction seventeenthTransaction = new Transaction();
        seventeenthTransaction.setTransactionId(1017);
        seventeenthTransaction.setMerchantName("PharmEasy");
        seventeenthTransaction.setPaymentType("UPI");
        seventeenthTransaction.setAmount("890");
        seventeenthTransaction.setUpiId("akshay@paytm");
        seventeenthTransaction.setDate("2026-04-07");
        seventeenthTransaction.setStatus("Success");
        boolean seventeenthAdded = paytm.addTransaction(seventeenthTransaction);
        System.out.println(seventeenthAdded);

        Transaction eighteenthTransaction = new Transaction();
        eighteenthTransaction.setTransactionId(1018);
        eighteenthTransaction.setMerchantName("Rapido");
        eighteenthTransaction.setPaymentType("Wallet");
        eighteenthTransaction.setAmount("165");
        eighteenthTransaction.setUpiId("akshay@paytm");
        eighteenthTransaction.setDate("2026-04-07");
        eighteenthTransaction.setStatus("Success");
        boolean eighteenthAdded = paytm.addTransaction(eighteenthTransaction);
        System.out.println(eighteenthAdded);

        Transaction nineteenthTransaction = new Transaction();
        nineteenthTransaction.setTransactionId(1019);
        nineteenthTransaction.setMerchantName("Ajio");
        nineteenthTransaction.setPaymentType("UPI");
        nineteenthTransaction.setAmount("1799");
        nineteenthTransaction.setUpiId("akshay@paytm");
        nineteenthTransaction.setDate("2026-04-07");
        nineteenthTransaction.setStatus("Success");
        boolean nineteenthAdded = paytm.addTransaction(nineteenthTransaction);
        System.out.println(nineteenthAdded);

        paytm.getTransactionDetails();

        System.out.println("----Main Ended----");
    }
}