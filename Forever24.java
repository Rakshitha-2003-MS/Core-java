class Forever24 {

    static String brandName;
    static String clothType;
    static String size;
    static String color;
    static double price;
    static String material;
    static String gender;
    static boolean isAvailable;
    static String pattern;
    static String season;
    static int stockCount;
    static String countryOfOrigin;

    public static boolean createCloth(String brName, String cType, String sz, String col, double pr, String mat, String gen, boolean available, 
										String pat, String seas, int stock, String origin) {

        boolean isClothCreated = false;

        boolean isBrandValid = false;
        boolean isTypeValid = false;
        boolean isSizeValid = false;
        boolean isColorValid = false;
        boolean isPriceValid = false;
        boolean isMaterialValid = false;
        boolean isGenderValid = false;
        boolean isAvailableValid = false;
        boolean isPatternValid = false;
        boolean isSeasonValid = false;
        boolean isStockValid = false;
        boolean isOriginValid = false;

        if (brName != null && !brName.isEmpty()) {
            brandName = brName;
            isBrandValid = true;
        } else {
            System.out.println("Brand name not valid");
        }

        if (cType != null && !cType.isEmpty()) {
            clothType = cType;
            isTypeValid = true;
        } else {
            System.out.println("Cloth type not valid");
        }

        if (sz != null && !sz.isEmpty()) {
            size = sz;
            isSizeValid = true;
        } else {
            System.out.println("Size not valid");
        }

        if (col != null && !col.isEmpty()) {
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color not valid");
        }

        if (pr > 0) {
            price = pr;
            isPriceValid = true;
        } else {
            System.out.println("Price not valid");
        }

        if (mat != null && !mat.isEmpty()) {
            material = mat;
            isMaterialValid = true;
        } else {
            System.out.println("Material not valid");
        }

        if (gen != null && !gen.isEmpty()) {
            gender = gen;
            isGenderValid = true;
        } else {
            System.out.println("Gender not valid");
        }

        isAvailable = available;
        isAvailableValid = true;

        if (pat != null && !pat.isEmpty()) {
            pattern = pat;
            isPatternValid = true;
        } else {
            System.out.println("Pattern not valid");
        }

        if (seas != null && !seas.isEmpty()) {
            season = seas;
            isSeasonValid = true;
        } else {
            System.out.println("Season not valid");
        }

        if (stock >= 0) {
            stockCount = stock;
            isStockValid = true;
        } else {
            System.out.println("Stock not valid");
        }

        if (origin != null && !origin.isEmpty()) {
            countryOfOrigin = origin;
            isOriginValid = true;
        } else {
            System.out.println("Country of origin not valid");
        }

        if (isBrandValid == true && isTypeValid == true && isSizeValid == true &&
            isColorValid == true && isPriceValid == true && isMaterialValid == true &&
            isGenderValid == true && isAvailableValid == true &&
            isPatternValid == true && isSeasonValid == true &&
            isStockValid == true && isOriginValid == true)

            isClothCreated = true;

        return isClothCreated;
    }

    public static void getCloth() {
        System.out.println("Fetching Cloth Details...........");
        System.out.println("Brand Name : " + brandName);
        System.out.println("Cloth Type : " + clothType);
        System.out.println("Size : " + size);
        System.out.println("Color : " + color);
        System.out.println("Price : " + price);
        System.out.println("Material : " + material);
        System.out.println("Gender : " + gender);
        System.out.println("Available : " + isAvailable);
        System.out.println("Pattern : " + pattern);
        System.out.println("Season : " + season);
        System.out.println("Stock Count : " + stockCount);
        System.out.println("Country of Origin : " + countryOfOrigin);
    }
}