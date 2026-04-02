class Esp32 {

    private int deviceId;
    private String boardName;
    private String wifiMode;          
    private boolean isBleEnabled;
    private int freeHeap;
    private String firmwareVersion;
    private boolean isConnected;

    public void setDeviceId(int deviceId) {
        this.deviceId = deviceId;
    }

    public int getDeviceId() {
        return this.deviceId;
    }

    public void setBoardName(String boardName) {
        this.boardName = boardName;
    }

    public String getBoardName() {
        return this.boardName;
    }

    public void setWifiMode(String wifiMode) {
        this.wifiMode = wifiMode;
    }

    public String getWifiMode() {
        return this.wifiMode;
    }

    public void setBleEnabled(boolean isBleEnabled) {
        this.isBleEnabled = isBleEnabled;
    }

    public boolean isBleEnabled() {
        return this.isBleEnabled;
    }

    public void setFreeHeap(int freeHeap) {
        this.freeHeap = freeHeap;
    }

    public int getFreeHeap() {
        return this.freeHeap;
    }

    public void setFirmwareVersion(String firmwareVersion) {
        this.firmwareVersion = firmwareVersion;
    }

    public String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public void setConnected(boolean connected) {
        this.isConnected = connected;
    }

    public boolean isConnected() {
        return this.isConnected;
    }
}