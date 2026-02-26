class Movie {
    static String movieName;
    static String director;
    static String producer;
    static String hero;
    static String heroine;
    static String budget;
    static String rating;
    public static boolean createMovie(String mName, String dir, String prod,String h, String her,String bud, String rate) {
        boolean isMovieCreated = false;
        boolean isMovieNameValid = false;
        boolean isDirectorValid = false;
        boolean isProducerValid = false;
        boolean isHeroValid = false;
        boolean isHeroineValid = false;
        boolean isBudgetValid = false;
        boolean isRatingValid = false;

        if (mName != null && !mName.isEmpty()) {
            System.out.println("Movie Name is valid");
            movieName = mName;
            isMovieNameValid = true;
        } else {
            System.out.println("Movie Name is not valid");
        }

        if (dir != null && !dir.isEmpty()) {
            System.out.println("Director is valid");
            director = dir;
            isDirectorValid = true;
        } else {
            System.out.println("Director is not valid");
        }

        if (prod != null && !prod.isEmpty()) {
            System.out.println("Producer is valid");
            producer = prod;
            isProducerValid = true;
        } else {
            System.out.println("Producer is not valid");
        }

        if (h != null && !h.isEmpty()) {
            System.out.println("Hero is valid");
            hero = h;
            isHeroValid = true;
        } else {
            System.out.println("Hero is not valid");
        }

        if (her != null && !her.isEmpty()) {
            System.out.println("Heroine is valid");
            heroine = her;
            isHeroineValid = true;
        } else {
            System.out.println("Heroine is not valid");
        }

        if (bud != null && !bud.isEmpty()) {
            System.out.println("Budget is valid");
            budget = bud;
            isBudgetValid = true;
        } else {
            System.out.println("Budget is not valid");
        }

        if (rate != null && !rate.isEmpty()) {
            System.out.println("Rating is valid");
            rating = rate;
            isRatingValid = true;
        } else {
            System.out.println("Rating is not valid");
        }

        if (isMovieNameValid && isDirectorValid && isProducerValid && isHeroValid && isHeroineValid && isBudgetValid && isRatingValid) {
            isMovieCreated = true;
        }
        return isMovieCreated;
    }
    public static void getMovieDetails() {
        System.out.println("Movie created successfully");
        System.out.println("Movie Name : " + movieName);
        System.out.println("Director : " + director);
        System.out.println("Producer : " + producer);
        System.out.println("Hero : " + hero);
        System.out.println("Heroine : " + heroine);
        System.out.println("Budget : " + budget);
        System.out.println("Rating : " + rating);
    }
}