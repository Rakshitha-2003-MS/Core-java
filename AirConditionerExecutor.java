class AirConditionerExecutor {

    public static void main(String[] cooling) {

        AirConditioner lgAirConditioner = new AirConditioner();
        lgAirConditioner.brand = "LG";
        lgAirConditioner.model = "Dual Inverter";
        lgAirConditioner.price = 48000;
        lgAirConditioner.type = "Split";
        lgAirConditioner.weight = 35;
        lgAirConditioner.warranty = 5;
        lgAirConditioner.working = true;

        String[] lgColors = {"White", "Silver", "Ivory"};
        lgAirConditioner.colors = lgColors;


        AirConditioner samsungAirConditioner = new AirConditioner();
        samsungAirConditioner.brand = "Samsung";
        samsungAirConditioner.model = "WindFree";
        samsungAirConditioner.price = 51000;
        samsungAirConditioner.type = "Split";
        samsungAirConditioner.weight = 36;
        samsungAirConditioner.warranty = 4;
        samsungAirConditioner.working = true;

        String[] samsungColors = {"White", "Grey", "Matte Black"};
        samsungAirConditioner.colors = samsungColors;


        AirConditioner daikinAirConditioner = new AirConditioner();
        daikinAirConditioner.brand = "Daikin";
        daikinAirConditioner.model = "FTKF Series";
        daikinAirConditioner.price = 53000;
        daikinAirConditioner.type = "Inverter Split";
        daikinAirConditioner.weight = 34;
        daikinAirConditioner.warranty = 5;
        daikinAirConditioner.working = true;

        String[] daikinColors = {"White", "Pearl White", "Champagne"};
        daikinAirConditioner.colors = daikinColors;


        AirConditioner voltasAirConditioner = new AirConditioner();
        voltasAirConditioner.brand = "Voltas";
        voltasAirConditioner.model = "Turbo Cool";
        voltasAirConditioner.price = 42000;
        voltasAirConditioner.type = "Window";
        voltasAirConditioner.weight = 40;
        voltasAirConditioner.warranty = 3;
        voltasAirConditioner.working = true;

        String[] voltasColors = {"White", "Off White"};
        voltasAirConditioner.colors = voltasColors;


        System.out.println("\nDetails of the air conditioner manufactured by " + lgAirConditioner.brand);
        System.out.println("The model of the air conditioner is " + lgAirConditioner.model);
        System.out.println("The price of the air conditioner is " + lgAirConditioner.price);
        System.out.println("The available colors are:");
        for(String color : lgAirConditioner.colors){
            System.out.println(color);
        }


        System.out.println("\nDetails of the air conditioner manufactured by " + samsungAirConditioner.brand);
        System.out.println("The model of the air conditioner is " + samsungAirConditioner.model);
        System.out.println("The price of the air conditioner is " + samsungAirConditioner.price);
        System.out.println("The available colors are:");
        for(String color : samsungAirConditioner.colors){
            System.out.println(color);
        }


        System.out.println("\nDetails of the air conditioner manufactured by " + daikinAirConditioner.brand);
        System.out.println("The model of the air conditioner is " + daikinAirConditioner.model);
        System.out.println("The price of the air conditioner is " + daikinAirConditioner.price);
        System.out.println("The available colors are:");
        for(String color : daikinAirConditioner.colors){
            System.out.println(color);
        }


        System.out.println("\nDetails of the air conditioner manufactured by " + voltasAirConditioner.brand);
        System.out.println("The model of the air conditioner is " + voltasAirConditioner.model);
        System.out.println("The price of the air conditioner is " + voltasAirConditioner.price);
        System.out.println("The available colors are:");
        for(String color : voltasAirConditioner.colors){
            System.out.println(color);
        }
    }
}