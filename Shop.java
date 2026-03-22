class Shop {

    double totalRevenue;

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public void addRevenue(double revenueGained) {
        totalRevenue = totalRevenue + revenueGained;
    }

    public void recordLoss(double lossAmount) {
        totalRevenue = totalRevenue - lossAmount;
    }
}