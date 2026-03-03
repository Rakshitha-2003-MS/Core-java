class MatExecutor {

    public static void main(String[] doorMat) {

        Mat mat = new Mat();
		
		mat.brand = "BoldFit";
        String brand = mat.brand;

        mat.color = "Blue";
        String color = mat.color;

        mat.price = 999.00;
        double price = mat.price;

        mat.material = "Rubber";
        String material = mat.material;

        mat.length = 6.0;
        double length = mat.length;

        mat.width = 2.0;
        double width = mat.width;

        mat.isFoldable = true;
        boolean isFoldable = mat.isFoldable;

        System.out.println("The brand is: " + brand);
        System.out.println("The color is: " + color);
        System.out.println("The price is: " + price);
        System.out.println("The material is: " + material);
        System.out.println("The length is: " + length);
        System.out.println("The width is: " + width);
        System.out.println("Is foldable: " + isFoldable);

    }
}