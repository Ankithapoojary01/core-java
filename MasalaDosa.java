class MasalaDosa {
    static String hotelName;
    static String price;
    static String size;
    static String isButterAdded;
    static String isExtraChutneyAvailable;
    public static boolean createMasalaDosa(String hName, String p,String s, String butter,String chutney) {
        boolean isMasalaDosaCreated = false;
        boolean isHotelNameValid = false;
        boolean isPriceValid = false;
        boolean isSizeValid = false;
        boolean isButterValid = false;
        boolean isChutneyValid = false;

        if (hName != null && !hName.isEmpty()) {
            System.out.println("Hotel Name is valid");
            hotelName = hName;
            isHotelNameValid = true;
        } else {
            System.out.println("Hotel Name is not valid");
        }

        if (p != null && !p.isEmpty()) {
            System.out.println("Price is valid");
            price = p;
            isPriceValid = true;
        } else {
            System.out.println("Price is not valid");
        }

        if (s != null && !s.isEmpty()) {
            System.out.println("Size is valid");
            size = s;
            isSizeValid = true;
        } else {
            System.out.println("Size is not valid");
        }

        if (butter != null && !butter.isEmpty()) {
            System.out.println("Butter option is valid");
            isButterAdded = butter;
            isButterValid = true;
        } else {
            System.out.println("Butter option is not valid");
        }

        if (chutney != null && !chutney.isEmpty()) {
            System.out.println("Extra Chutney option is valid");
            isExtraChutneyAvailable = chutney;
            isChutneyValid = true;
        } else {
            System.out.println("Extra Chutney option is not valid");
        }

        if (isHotelNameValid && isPriceValid && isSizeValid && isButterValid && isChutneyValid) {
            isMasalaDosaCreated = true;
        }
        return isMasalaDosaCreated;
    }
    public static void getMasalaDosaDetails() {
        System.out.println("Masala Dosa created successfully");
        System.out.println("Hotel Name : " + hotelName);
        System.out.println("Price : " + price);
        System.out.println("Size : " + size);
        System.out.println("Butter Added : " + isButterAdded);
        System.out.println("Extra Chutney Available : " + isExtraChutneyAvailable);
    }
}