class WarehouseExecutor {

    public static void main(String[] warehouseData) {
        AmazonWarehouse warehouse = new AmazonWarehouse();
        warehouse.receivePackages(500);
        warehouse.dispatchPackages(150);
        System.out.println(warehouse.getStoredPackages());
    }
}