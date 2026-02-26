class Playstore {
    static String appName;
    static String developerName;
    static String category;
    static String rating;
    static String downloads;
    static String size;
    static String version;
    static String isFree;
    static String isInAppPurchaseAvailable;
    public static boolean createApp(String aName, String dName, String cat,String rate, String down, String s,String ver, String free, String inApp) {
        boolean isAppCreated = false;
        boolean isAppNameValid = false;
        boolean isDeveloperValid = false;
        boolean isCategoryValid = false;
        boolean isRatingValid = false;
        boolean isDownloadsValid = false;
        boolean isSizeValid = false;
        boolean isVersionValid = false;
        boolean isFreeValid = false;
        boolean isInAppValid = false;

        if (aName != null && !aName.isEmpty()) {
            System.out.println("App Name is valid");
            appName = aName;
            isAppNameValid = true;
        } else {
            System.out.println("App Name is not valid");
        }

        if (dName != null && !dName.isEmpty()) {
            System.out.println("Developer Name is valid");
            developerName = dName;
            isDeveloperValid = true;
        } else {
            System.out.println("Developer Name is not valid");
        }

        if (cat != null && !cat.isEmpty()) {
            System.out.println("Category is valid");
            category = cat;
            isCategoryValid = true;
        } else {
            System.out.println("Category is not valid");
        }

        if (rate != null && !rate.isEmpty()) {
            System.out.println("Rating is valid");
            rating = rate;
            isRatingValid = true;
        } else {
            System.out.println("Rating is not valid");
        }

        if (down != null && !down.isEmpty()) {
            System.out.println("Downloads is valid");
            downloads = down;
            isDownloadsValid = true;
        } else {
            System.out.println("Downloads is not valid");
        }

        if (s != null && !s.isEmpty()) {
            System.out.println("Size is valid");
            size = s;
            isSizeValid = true;
        } else {
            System.out.println("Size is not valid");
        }

        if (ver != null && !ver.isEmpty()) {
            System.out.println("Version is valid");
            version = ver;
            isVersionValid = true;
        } else {
            System.out.println("Version is not valid");
        }

        if (free != null && !free.isEmpty()) {
            System.out.println("Free option is valid");
            isFree = free;
            isFreeValid = true;
        } else {
            System.out.println("Free option is not valid");
        }

        if (inApp != null && !inApp.isEmpty()) {
            System.out.println("In-App Purchase option is valid");
            isInAppPurchaseAvailable = inApp;
            isInAppValid = true;
        } else {
            System.out.println("In-App Purchase option is not valid");
        }

        if (isAppNameValid && isDeveloperValid && isCategoryValid && isRatingValid && isDownloadsValid && isSizeValid && isVersionValid && isFreeValid && isInAppValid) {
            isAppCreated = true;
        }
        return isAppCreated;
    }
    public static void getAppDetails() {
        System.out.println("The App is created successfully");
        System.out.println("App Name : " + appName);
        System.out.println("Developer Name : " + developerName);
        System.out.println("Category : " + category);
        System.out.println("Rating : " + rating);
        System.out.println("Downloads : " + downloads);
        System.out.println("Size : " + size);
        System.out.println("Version : " + version);
        System.out.println("Is Free : " + isFree);
        System.out.println("In-App Purchase Available : " + isInAppPurchaseAvailable);
    }
}