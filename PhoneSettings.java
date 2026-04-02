class PhoneSettings {

    private int settingsId;
    private String phoneModel;
    private boolean isDarkModeEnabled;
    private int brightnessLevel;    
    private boolean isBluetoothOn;
    private boolean isWifiOn;
    private String ringtone;

    public void setSettingsId(int settingsId) {
        this.settingsId = settingsId;
    }

    public int getSettingsId() {
        return this.settingsId;
    }

    public void setPhoneModel(String phoneModel) {
        this.phoneModel = phoneModel;
    }

    public String getPhoneModel() {
        return this.phoneModel;
    }

    public void setDarkModeEnabled(boolean darkModeEnabled) {
        this.isDarkModeEnabled = darkModeEnabled;
    }

    public boolean isDarkModeEnabled() {
        return this.isDarkModeEnabled;
    }

    public void setBrightnessLevel(int brightnessLevel) {
        this.brightnessLevel = brightnessLevel;
    }

    public int getBrightnessLevel() {
        return this.brightnessLevel;
    }

    public void setBluetoothOn(boolean bluetoothOn) {
        this.isBluetoothOn = bluetoothOn;
    }

    public boolean isBluetoothOn() {
        return this.isBluetoothOn;
    }

    public void setWifiOn(boolean wifiOn) {
        this.isWifiOn = wifiOn;
    }

    public boolean isWifiOn() {
        return this.isWifiOn;
    }

    public void setRingtone(String ringtone) {
        this.ringtone = ringtone;
    }

    public String getRingtone() {
        return this.ringtone;
    }
}