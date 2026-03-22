class RouterExecutor {

    public static void main(String[] routerData) {
        WiFiRouter router = new WiFiRouter();
        System.out.println(router.connectInternet());
    }
}