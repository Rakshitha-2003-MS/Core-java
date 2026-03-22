class WalletExecutor {

    public static void main(String[] cash) {
        DigitalWallet wallet = new DigitalWallet();
        wallet.addMoney(2000);
        wallet.spendMoney(500);
        System.out.println(wallet.getBalanceAmount());
    }
}