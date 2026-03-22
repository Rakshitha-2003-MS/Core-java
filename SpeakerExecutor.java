class SpeakerExecutor {

    public static void main(String[] sound) {
        BluetoothSpeaker speaker = new BluetoothSpeaker();
        System.out.println(speaker.playSound());
    }
}