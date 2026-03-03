class DoloExecutor {

    public static void main(String[] medicine) {

        Dolo dolo = new Dolo();
		
		dolo.tabletId = 2001;
        int tabletId = dolo.tabletId;

        dolo.tabletName = "Dolo 650";
        String tabletName = dolo.tabletName;

        dolo.dosageMg = 650;
        int dosageMg = dolo.dosageMg;

        dolo.price = 32.75;
        double price = dolo.price;

        dolo.expiryDate = "15-09-2027";
        String expiryDate = dolo.expiryDate;

        dolo.isAvailable = true;
        boolean isAvailable = dolo.isAvailable;

        dolo.manufacturer = "Micro Labs Ltd";
        String manufacturer = dolo.manufacturer;
		
		System.out.println("The tablet id is: " + tabletId);
        System.out.println("The tablet name is: " + tabletName);
        System.out.println("The dosage (mg) is: " + dosageMg);
        System.out.println("The price is: " + price);
        System.out.println("The expiry date is: " + expiryDate);
        System.out.println("Is available: " + isAvailable);
        System.out.println("The manufacturer is: " + manufacturer);

    }
}