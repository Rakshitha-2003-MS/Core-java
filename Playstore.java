class Playstore {

    static String appName;
    static String developerName;
    static double appSizeMB;
    static double rating;
    static int downloads;
    static boolean isFree;
    static String category;
    static String version;
    static String lastUpdated;

    public static boolean createApp(String appNm, String devNm, double sizeMB, double rate, int down, boolean free, String cat,
                                    String ver, String updated) {

        boolean isAppCreated = false;
        boolean isAppNameValid = false;
        boolean isDeveloperValid = false;
        boolean isSizeValid = false;
        boolean isRatingValid = false;
        boolean isDownloadsValid = false;
        boolean isFreeValid = false;
        boolean isCategoryValid = false;
        boolean isVersionValid = false;
        boolean isUpdatedValid = false;

        if (appNm != null && !appNm.isEmpty()) {
            appName = appNm;
            isAppNameValid = true;
        } else {
            System.out.println("App name not valid");
        }

        if (devNm != null && !devNm.isEmpty()) {
            developerName = devNm;
            isDeveloperValid = true;
        } else {
            System.out.println("Developer name not valid");
        }

        if (sizeMB > 0) {
            appSizeMB = sizeMB;
            isSizeValid = true;
        } else {
            System.out.println("App size not valid");
        }

        if (rate >= 0 && rate <= 5) {
            rating = rate;
            isRatingValid = true;
        } else {
            System.out.println("Rating not valid");
        }

        if (down >= 0) {
            downloads = down;
            isDownloadsValid = true;
        } else {
            System.out.println("Downloads not valid");
        }

        isFree = free;
        isFreeValid = true;

        if (cat != null && !cat.isEmpty()) {
            category = cat;
            isCategoryValid = true;
        } else {
            System.out.println("Category not valid");
        }

        if (ver != null && !ver.isEmpty()) {
            version = ver;
            isVersionValid = true;
        } else {
            System.out.println("Version not valid");
        }

        if (updated != null && !updated.isEmpty()) {
            lastUpdated = updated;
            isUpdatedValid = true;
        } else {
            System.out.println("Last updated date not valid");
        }

        if (isAppNameValid == true && isDeveloperValid == true && isSizeValid == true &&
            isRatingValid == true && isDownloadsValid == true && isFreeValid == true &&
            isCategoryValid == true && isVersionValid == true &&
            isUpdatedValid == true)

            isAppCreated = true;

        return isAppCreated;
    }

    public static void getAppDetails() {
        System.out.println("Fetching App Details...........");
        System.out.println("App Name : " + appName);
        System.out.println("Developer Name : " + developerName);
        System.out.println("App Size (MB) : " + appSizeMB);
        System.out.println("Rating : " + rating);
        System.out.println("Downloads : " + downloads);
        System.out.println("Is Free : " + isFree);
        System.out.println("Category : " + category);
        System.out.println("Version : " + version);
        System.out.println("Last Updated : " + lastUpdated);
    }
}