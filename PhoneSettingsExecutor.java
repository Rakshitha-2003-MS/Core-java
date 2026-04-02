class PhoneSettingsExecutor {

    public static void main(String[] mobile) {

        PhoneSettings phoneUser1 = new PhoneSettings();
        phoneUser1.setSettingsId(1001);
        phoneUser1.setPhoneModel("Samsung Galaxy S25");
        phoneUser1.setDarkModeEnabled(true);
        phoneUser1.setBrightnessLevel(75);
        phoneUser1.setBluetoothOn(true);
        phoneUser1.setWifiOn(true);
        phoneUser1.setRingtone("Nature Calm");

        System.out.println("The settings id is : " + phoneUser1.getSettingsId());
        System.out.println("The phone model is : " + phoneUser1.getPhoneModel());
        System.out.println("The dark mode enabled is : " + phoneUser1.isDarkModeEnabled());
        System.out.println("The brightness level is : " + phoneUser1.getBrightnessLevel());
        System.out.println("The bluetooth on is : " + phoneUser1.isBluetoothOn());
        System.out.println("The wifi on is : " + phoneUser1.isWifiOn());
        System.out.println("The ringtone is : " + phoneUser1.getRingtone());
        System.out.println();

        PhoneSettings phoneUser2 = new PhoneSettings();
        phoneUser2.setSettingsId(1002);
        phoneUser2.setPhoneModel("iPhone 17");
        phoneUser2.setDarkModeEnabled(false);
        phoneUser2.setBrightnessLevel(50);
        phoneUser2.setBluetoothOn(false);
        phoneUser2.setWifiOn(true);
        phoneUser2.setRingtone("Default Tone");

        System.out.println("The settings id is : " + phoneUser2.getSettingsId());
        System.out.println("The phone model is : " + phoneUser2.getPhoneModel());
        System.out.println("The dark mode enabled is : " + phoneUser2.isDarkModeEnabled());
        System.out.println("The brightness level is : " + phoneUser2.getBrightnessLevel());
        System.out.println("The bluetooth on is : " + phoneUser2.isBluetoothOn());
        System.out.println("The wifi on is : " + phoneUser2.isWifiOn());
        System.out.println("The ringtone is : " + phoneUser2.getRingtone());
        System.out.println();

        PhoneSettings phoneUser3 = new PhoneSettings();
        phoneUser3.setSettingsId(1003);
        phoneUser3.setPhoneModel("OnePlus 13");
        phoneUser3.setDarkModeEnabled(true);
        phoneUser3.setBrightnessLevel(85);
        phoneUser3.setBluetoothOn(true);
        phoneUser3.setWifiOn(true);
        phoneUser3.setRingtone("City Night");

        System.out.println("The settings id is : " + phoneUser3.getSettingsId());
        System.out.println("The phone model is : " + phoneUser3.getPhoneModel());
        System.out.println("The dark mode enabled is : " + phoneUser3.isDarkModeEnabled());
        System.out.println("The brightness level is : " + phoneUser3.getBrightnessLevel());
        System.out.println("The bluetooth on is : " + phoneUser3.isBluetoothOn());
        System.out.println("The wifi on is : " + phoneUser3.isWifiOn());
        System.out.println("The ringtone is : " + phoneUser3.getRingtone());
        System.out.println();

        PhoneSettings phoneUser4 = new PhoneSettings();
        phoneUser4.setSettingsId(1004);
        phoneUser4.setPhoneModel("Google Pixel 10");
        phoneUser4.setDarkModeEnabled(false);
        phoneUser4.setBrightnessLevel(60);
        phoneUser4.setBluetoothOn(true);
        phoneUser4.setWifiOn(true);
        phoneUser4.setRingtone("Vintage Bell");

        System.out.println("The settings id is : " + phoneUser4.getSettingsId());
        System.out.println("The phone model is : " + phoneUser4.getPhoneModel());
        System.out.println("The dark mode enabled is : " + phoneUser4.isDarkModeEnabled());
        System.out.println("The brightness level is : " + phoneUser4.getBrightnessLevel());
        System.out.println("The bluetooth on is : " + phoneUser4.isBluetoothOn());
        System.out.println("The wifi on is : " + phoneUser4.isWifiOn());
        System.out.println("The ringtone is : " + phoneUser4.getRingtone());
        System.out.println();

        PhoneSettings phoneUser5 = new PhoneSettings();
        phoneUser5.setSettingsId(1005);
        phoneUser5.setPhoneModel("Xiaomi 14");
        phoneUser5.setDarkModeEnabled(true);
        phoneUser5.setBrightnessLevel(70);
        phoneUser5.setBluetoothOn(true);
        phoneUser5.setWifiOn(false);
        phoneUser5.setRingtone("Raindrop");

        System.out.println("The settings id is : " + phoneUser5.getSettingsId());
        System.out.println("The phone model is : " + phoneUser5.getPhoneModel());
        System.out.println("The dark mode enabled is : " + phoneUser5.isDarkModeEnabled());
        System.out.println("The brightness level is : " + phoneUser5.getBrightnessLevel());
        System.out.println("The bluetooth on is : " + phoneUser5.isBluetoothOn());
        System.out.println("The wifi on is : " + phoneUser5.isWifiOn());
        System.out.println("The ringtone is : " + phoneUser5.getRingtone());
        System.out.println();

        PhoneSettings phoneUser6 = new PhoneSettings();
        phoneUser6.setSettingsId(1006);
        phoneUser6.setPhoneModel("Realme GT 8");
        phoneUser6.setDarkModeEnabled(false);
        phoneUser6.setBrightnessLevel(45);
        phoneUser6.setBluetoothOn(false);
        phoneUser6.setWifiOn(true);
        phoneUser6.setRingtone("Alert Tone");

        System.out.println("The settings id is : " + phoneUser6.getSettingsId());
        System.out.println("The phone model is : " + phoneUser6.getPhoneModel());
        System.out.println("The dark mode enabled is : " + phoneUser6.isDarkModeEnabled());
        System.out.println("The brightness level is : " + phoneUser6.getBrightnessLevel());
        System.out.println("The bluetooth on is : " + phoneUser6.isBluetoothOn());
        System.out.println("The wifi on is : " + phoneUser6.isWifiOn());
        System.out.println("The ringtone is : " + phoneUser6.getRingtone());
        System.out.println();

        PhoneSettings phoneUser7 = new PhoneSettings();
        phoneUser7.setSettingsId(1007);
        phoneUser7.setPhoneModel("Nothing Phone 3");
        phoneUser7.setDarkModeEnabled(true);
        phoneUser7.setBrightnessLevel(65);
        phoneUser7.setBluetoothOn(true);
        phoneUser7.setWifiOn(true);
        phoneUser7.setRingtone("Glitch");

        System.out.println("The settings id is : " + phoneUser7.getSettingsId());
        System.out.println("The phone model is : " + phoneUser7.getPhoneModel());
        System.out.println("The dark mode enabled is : " + phoneUser7.isDarkModeEnabled());
        System.out.println("The brightness level is : " + phoneUser7.getBrightnessLevel());
        System.out.println("The bluetooth on is : " + phoneUser7.isBluetoothOn());
        System.out.println("The wifi on is : " + phoneUser7.isWifiOn());
        System.out.println("The ringtone is : " + phoneUser7.getRingtone());
        System.out.println();

        PhoneSettings phoneUser8 = new PhoneSettings();
        phoneUser8.setSettingsId(1008);
        phoneUser8.setPhoneModel("Vivo X100");
        phoneUser8.setDarkModeEnabled(false);
        phoneUser8.setBrightnessLevel(55);
        phoneUser8.setBluetoothOn(true);
        phoneUser8.setWifiOn(true);
        phoneUser8.setRingtone("Calm Breeze");

        System.out.println("The settings id is : " + phoneUser8.getSettingsId());
        System.out.println("The phone model is : " + phoneUser8.getPhoneModel());
        System.out.println("The dark mode enabled is : " + phoneUser8.isDarkModeEnabled());
        System.out.println("The brightness level is : " + phoneUser8.getBrightnessLevel());
        System.out.println("The bluetooth on is : " + phoneUser8.isBluetoothOn());
        System.out.println("The wifi on is : " + phoneUser8.isWifiOn());
        System.out.println("The ringtone is : " + phoneUser8.getRingtone());
        System.out.println();

        PhoneSettings phoneUser9 = new PhoneSettings();
        phoneUser9.setSettingsId(1009);
        phoneUser9.setPhoneModel("Oppo F23");
        phoneUser9.setDarkModeEnabled(true);
        phoneUser9.setBrightnessLevel(78);
        phoneUser9.setBluetoothOn(false);
        phoneUser9.setWifiOn(true);
        phoneUser9.setRingtone("Chime");

        System.out.println("The settings id is : " + phoneUser9.getSettingsId());
        System.out.println("The phone model is : " + phoneUser9.getPhoneModel());
        System.out.println("The dark mode enabled is : " + phoneUser9.isDarkModeEnabled());
        System.out.println("The brightness level is : " + phoneUser9.getBrightnessLevel());
        System.out.println("The bluetooth on is : " + phoneUser9.isBluetoothOn());
        System.out.println("The wifi on is : " + phoneUser9.isWifiOn());
        System.out.println("The ringtone is : " + phoneUser9.getRingtone());
        System.out.println();

        PhoneSettings phoneUser10 = new PhoneSettings();
        phoneUser10.setSettingsId(1010);
        phoneUser10.setPhoneModel("Nokia 2780 Flip");
        phoneUser10.setDarkModeEnabled(false);
        phoneUser10.setBrightnessLevel(60);
        phoneUser10.setBluetoothOn(true);
        phoneUser10.setWifiOn(false);
        phoneUser10.setRingtone("Classical Ring");

        System.out.println("The settings id is : " + phoneUser10.getSettingsId());
        System.out.println("The phone model is : " + phoneUser10.getPhoneModel());
        System.out.println("The dark mode enabled is : " + phoneUser10.isDarkModeEnabled());
        System.out.println("The brightness level is : " + phoneUser10.getBrightnessLevel());
        System.out.println("The bluetooth on is : " + phoneUser10.isBluetoothOn());
        System.out.println("The wifi on is : " + phoneUser10.isWifiOn());
        System.out.println("The ringtone is : " + phoneUser10.getRingtone());

    }
}