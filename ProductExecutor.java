class ProductExecutor {

    public static void main(String[] product) {
        MobileProduct mobile = new MobileProduct();
        mobile.addStock(50);
        //mobile.removeStock(10);
        System.out.println(mobile.getStock());
    }
}