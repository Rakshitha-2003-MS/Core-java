class Movie {

    static String movieName;
    static String director;
    static String hero;
    static String heroine;
    static double budget;
    static String language;
    static int durationMinutes;

    public static boolean createMovie(String movNm, String dir, String hr, String hrn, double bud, String lang, int duration) {

        boolean isMovieCreated = false;
        boolean isMovieNameValid = false;
        boolean isDirectorValid = false;
        boolean isHeroValid = false;
        boolean isHeroineValid = false;
        boolean isBudgetValid = false;
        boolean isLanguageValid = false;
        boolean isDurationValid = false;

        if (movNm != null && !movNm.isEmpty()) {
            movieName = movNm;
            isMovieNameValid = true;
        } else {
            System.out.println("Movie name not valid");
        }

        if (dir != null && !dir.isEmpty()) {
            director = dir;
            isDirectorValid = true;
        } else {
            System.out.println("Director not valid");
        }

        if (hr != null && !hr.isEmpty()) {
            hero = hr;
            isHeroValid = true;
        } else {
            System.out.println("Hero not valid");
        }

        if (hrn != null && !hrn.isEmpty()) {
            heroine = hrn;
            isHeroineValid = true;
        } else {
            System.out.println("Heroine not valid");
        }

        if (bud > 0) {
            budget = bud;
            isBudgetValid = true;
        } else {
            System.out.println("Budget not valid");
        }

        if (lang != null && !lang.isEmpty()) {
            language = lang;
            isLanguageValid = true;
        } else {
            System.out.println("Language not valid");
        }

        if (duration > 0) {
            durationMinutes = duration;
            isDurationValid = true;
        } else {
            System.out.println("Duration not valid");
        }

        if (isMovieNameValid == true && isDirectorValid == true &&
            isHeroValid == true && isHeroineValid == true &&
            isBudgetValid == true && isLanguageValid == true &&
            isDurationValid == true)

            isMovieCreated = true;

        return isMovieCreated;
    }

    public static void getMovieDetails() {
        System.out.println("Fetching Movie Details...........");
        System.out.println("Movie Name : " + movieName);
        System.out.println("Director : " + director);
        System.out.println("Hero : " + hero);
        System.out.println("Heroine : " + heroine);
        System.out.println("Budget : " + budget);
        System.out.println("Language : " + language);
        System.out.println("Duration (minutes) : " + durationMinutes);
    }
}