class PillowExecutor {

    public static void main(String[] sleep) {

        Pillow pillow = new Pillow();
		
		pillow.pillowId = 101;
        int pillowId = pillow.pillowId;

        pillow.brand = "SleepyHead";
        String brand = pillow.brand;

        pillow.color = "White";
        String color = pillow.color;

        pillow.price = 799.00;
        double price = pillow.price;

        pillow.material = "Cotton";
        String material = pillow.material;

        pillow.isMemoryFoam = true;
        boolean isMemoryFoam = pillow.isMemoryFoam;

        pillow.isWashable = true;
        boolean isWashable = pillow.isWashable;

        pillow.warrantyYears = 2;
        int warranty = pillow.warrantyYears;

        System.out.println("The pillow id is: " + pillowId);
        System.out.println("The brand is: " + brand);
        System.out.println("The color is: " + color);
        System.out.println("The price is: " + price);
        System.out.println("The material is: " + material);
        System.out.println("Is memory foam: " + isMemoryFoam);
        System.out.println("Is washable: " + isWashable);
        System.out.println("Warranty years: " + warranty);

    }
}