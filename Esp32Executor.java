class Esp32Executor {

    public static void main(String[] espBoards) {

        Esp32 esp32Device1 = new Esp32();
        esp32Device1.setDeviceId(3001);
        esp32Device1.setBoardName("ESP32-DevKitC");
        esp32Device1.setWifiMode("Station");
        esp32Device1.setBleEnabled(true);
        esp32Device1.setFreeHeap(280000);
        esp32Device1.setFirmwareVersion("v2.0.8");
        esp32Device1.setConnected(true);

        System.out.println("The device id is : " + esp32Device1.getDeviceId());
        System.out.println("The board name is : " + esp32Device1.getBoardName());
        System.out.println("The wifi mode is : " + esp32Device1.getWifiMode());
        System.out.println("The ble enabled is : " + esp32Device1.isBleEnabled());
        System.out.println("The free heap is : " + esp32Device1.getFreeHeap());
        System.out.println("The firmware version is : " + esp32Device1.getFirmwareVersion());
        System.out.println("The connected status is : " + esp32Device1.isConnected());
        System.out.println();

        Esp32 esp32Device2 = new Esp32();
        esp32Device2.setDeviceId(3002);
        esp32Device2.setBoardName("NodeMCU ESP32");
        esp32Device2.setWifiMode("AP");
        esp32Device2.setBleEnabled(false);
        esp32Device2.setFreeHeap(240000);
        esp32Device2.setFirmwareVersion("v1.0.6");
        esp32Device2.setConnected(false);

        System.out.println("The device id is : " + esp32Device2.getDeviceId());
        System.out.println("The board name is : " + esp32Device2.getBoardName());
        System.out.println("The wifi mode is : " + esp32Device2.getWifiMode());
        System.out.println("The ble enabled is : " + esp32Device2.isBleEnabled());
        System.out.println("The free heap is : " + esp32Device2.getFreeHeap());
        System.out.println("The firmware version is : " + esp32Device2.getFirmwareVersion());
        System.out.println("The connected status is : " + esp32Device2.isConnected());
        System.out.println();

        Esp32 esp32Device3 = new Esp32();
        esp32Device3.setDeviceId(3003);
        esp32Device3.setBoardName("Wemos D1 ESP32");
        esp32Device3.setWifiMode("AP+Station");
        esp32Device3.setBleEnabled(true);
        esp32Device3.setFreeHeap(260000);
        esp32Device3.setFirmwareVersion("v2.1.0");
        esp32Device3.setConnected(true);

        System.out.println("The device id is : " + esp32Device3.getDeviceId());
        System.out.println("The board name is : " + esp32Device3.getBoardName());
        System.out.println("The wifi mode is : " + esp32Device3.getWifiMode());
        System.out.println("The ble enabled is : " + esp32Device3.isBleEnabled());
        System.out.println("The free heap is : " + esp32Device3.getFreeHeap());
        System.out.println("The firmware version is : " + esp32Device3.getFirmwareVersion());
        System.out.println("The connected status is : " + esp32Device3.isConnected());
        System.out.println();

        Esp32 esp32Device4 = new Esp32();
        esp32Device4.setDeviceId(3004);
        esp32Device4.setBoardName("ESP32-Lolin");
        esp32Device4.setWifiMode("Station");
        esp32Device4.setBleEnabled(false);
        esp32Device4.setFreeHeap(270000);
        esp32Device4.setFirmwareVersion("v1.4.2");
        esp32Device4.setConnected(false);

        System.out.println("The device id is : " + esp32Device4.getDeviceId());
        System.out.println("The board name is : " + esp32Device4.getBoardName());
        System.out.println("The wifi mode is : " + esp32Device4.getWifiMode());
        System.out.println("The ble enabled is : " + esp32Device4.isBleEnabled());
        System.out.println("The free heap is : " + esp32Device4.getFreeHeap());
        System.out.println("The firmware version is : " + esp32Device4.getFirmwareVersion());
        System.out.println("The connected status is : " + esp32Device4.isConnected());
        System.out.println();

        Esp32 esp32Device5 = new Esp32();
        esp32Device5.setDeviceId(3005);
        esp32Device5.setBoardName("ESP32-Cam");
        esp32Device5.setWifiMode("Station");
        esp32Device5.setBleEnabled(true);
        esp32Device5.setFreeHeap(250000);
        esp32Device5.setFirmwareVersion("v2.0.5");
        esp32Device5.setConnected(true);

        System.out.println("The device id is : " + esp32Device5.getDeviceId());
        System.out.println("The board name is : " + esp32Device5.getBoardName());
        System.out.println("The wifi mode is : " + esp32Device5.getWifiMode());
        System.out.println("The ble enabled is : " + esp32Device5.isBleEnabled());
        System.out.println("The free heap is : " + esp32Device5.getFreeHeap());
        System.out.println("The firmware version is : " + esp32Device5.getFirmwareVersion());
        System.out.println("The connected status is : " + esp32Device5.isConnected());
        System.out.println();

        Esp32 esp32Device6 = new Esp32();
        esp32Device6.setDeviceId(3006);
        esp32Device6.setBoardName("ESP32-S2");
        esp32Device6.setWifiMode("AP");
        esp32Device6.setBleEnabled(false);
        esp32Device6.setFreeHeap(230000);
        esp32Device6.setFirmwareVersion("v1.3.1");
        esp32Device6.setConnected(false);

        System.out.println("The device id is : " + esp32Device6.getDeviceId());
        System.out.println("The board name is : " + esp32Device6.getBoardName());
        System.out.println("The wifi mode is : " + esp32Device6.getWifiMode());
        System.out.println("The ble enabled is : " + esp32Device6.isBleEnabled());
        System.out.println("The free heap is : " + esp32Device6.getFreeHeap());
        System.out.println("The firmware version is : " + esp32Device6.getFirmwareVersion());
        System.out.println("The connected status is : " + esp32Device6.isConnected());
        System.out.println();

        Esp32 esp32Device7 = new Esp32();
        esp32Device7.setDeviceId(3007);
        esp32Device7.setBoardName("ESP32-TTGO LoRa");
        esp32Device7.setWifiMode("AP+Station");
        esp32Device7.setBleEnabled(true);
        esp32Device7.setFreeHeap(265000);
        esp32Device7.setFirmwareVersion("v2.2.0");
        esp32Device7.setConnected(true);

        System.out.println("The device id is : " + esp32Device7.getDeviceId());
        System.out.println("The board name is : " + esp32Device7.getBoardName());
        System.out.println("The wifi mode is : " + esp32Device7.getWifiMode());
        System.out.println("The ble enabled is : " + esp32Device7.isBleEnabled());
        System.out.println("The free heap is : " + esp32Device7.getFreeHeap());
        System.out.println("The firmware version is : " + esp32Device7.getFirmwareVersion());
        System.out.println("The connected status is : " + esp32Device7.isConnected());
        System.out.println();

        Esp32 esp32Device8 = new Esp32();
        esp32Device8.setDeviceId(3008);
        esp32Device8.setBoardName("ESP32-Heltec OLED");
        esp32Device8.setWifiMode("Station");
        esp32Device8.setBleEnabled(true);
        esp32Device8.setFreeHeap(275000);
        esp32Device8.setFirmwareVersion("v2.0.9");
        esp32Device8.setConnected(false);

        System.out.println("The device id is : " + esp32Device8.getDeviceId());
        System.out.println("The board name is : " + esp32Device8.getBoardName());
        System.out.println("The wifi mode is : " + esp32Device8.getWifiMode());
        System.out.println("The ble enabled is : " + esp32Device8.isBleEnabled());
        System.out.println("The free heap is : " + esp32Device8.getFreeHeap());
        System.out.println("The firmware version is : " + esp32Device8.getFirmwareVersion());
        System.out.println("The connected status is : " + esp32Device8.isConnected());
        System.out.println();

        Esp32 esp32Device9 = new Esp32();
        esp32Device9.setDeviceId(3009);
        esp32Device9.setBoardName("ESP32-Thing Plus");
        esp32Device9.setWifiMode("AP");
        esp32Device9.setBleEnabled(false);
        esp32Device9.setFreeHeap(255000);
        esp32Device9.setFirmwareVersion("v1.8.3");
        esp32Device9.setConnected(true);

        System.out.println("The device id is : " + esp32Device9.getDeviceId());
        System.out.println("The board name is : " + esp32Device9.getBoardName());
        System.out.println("The wifi mode is : " + esp32Device9.getWifiMode());
        System.out.println("The ble enabled is : " + esp32Device9.isBleEnabled());
        System.out.println("The free heap is : " + esp32Device9.getFreeHeap());
        System.out.println("The firmware version is : " + esp32Device9.getFirmwareVersion());
        System.out.println("The connected status is : " + esp32Device9.isConnected());
        System.out.println();

        Esp32 esp32Device10 = new Esp32();
        esp32Device10.setDeviceId(3010);
        esp32Device10.setBoardName("ESP32-DevKit‑S3");
        esp32Device10.setWifiMode("AP+Station");
        esp32Device10.setBleEnabled(true);
        esp32Device10.setFreeHeap(290000);
        esp32Device10.setFirmwareVersion("v3.0.0");
        esp32Device10.setConnected(true);

        System.out.println("The device id is : " + esp32Device10.getDeviceId());
        System.out.println("The board name is : " + esp32Device10.getBoardName());
        System.out.println("The wifi mode is : " + esp32Device10.getWifiMode());
        System.out.println("The ble enabled is : " + esp32Device10.isBleEnabled());
        System.out.println("The free heap is : " + esp32Device10.getFreeHeap());
        System.out.println("The firmware version is : " + esp32Device10.getFirmwareVersion());
        System.out.println("The connected status is : " + esp32Device10.isConnected());
    }
}