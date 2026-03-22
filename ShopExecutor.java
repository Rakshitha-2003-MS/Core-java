class ShopExecutor {

    public static void main(String[] groceries) {
        SuperMarket market = new SuperMarket();
        market.addRevenue(50000);
        market.recordLoss(15000);
        System.out.println(market.getTotalRevenue());
    }
}