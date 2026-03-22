class Wallet {

    double balanceAmount;

    public double getBalanceAmount() {
        return balanceAmount;
    }

    public void addMoney(double amountAdded) {
        balanceAmount = balanceAmount + amountAdded;
    }

    public void spendMoney(double amountSpent) {
        balanceAmount = balanceAmount - amountSpent;
    }
}