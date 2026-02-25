class CameraExecutor {
    public static void main(String[] args) {

        boolean createCamera = Camera.createCamera("Canon", "EOS 1500D", 45999.0, 24, "Wide Angle", true, true, "Black", 2, "CMOS");

        Camera.getCameraDetails();
    }
}