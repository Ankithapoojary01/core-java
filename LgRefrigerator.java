class LgRefrigerator {
    static String brandName;
    static String model;
    static String capacity;
    static String energyRating;
    static String type;             
    static String color;
    static String price;
    static String inverterTechnology;
    static String warrantyYears;
    static String smartFeature;
    public static boolean createRefrigerator(String bName, String m, String cap,String rating, String t, String col,String p, String inverter,String warranty, String smart) {
        boolean isRefrigeratorCreated = false;
        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isCapacityValid = false;
        boolean isRatingValid = false;
        boolean isTypeValid = false;
        boolean isColorValid = false;
        boolean isPriceValid = false;
        boolean isInverterValid = false;
        boolean isWarrantyValid = false;
        boolean isSmartValid = false;

        if (bName != null && !bName.isEmpty()) {
            System.out.println("Brand Name is valid");
            brandName = bName;
            isBrandValid = true;
        } else {
            System.out.println("Brand Name is not valid");
        }

        if (m != null && !m.isEmpty()) {
            System.out.println("Model is valid");
            model = m;
            isModelValid = true;
        } else {
            System.out.println("Model is not valid");
        }

        if (cap != null && !cap.isEmpty()) {
            System.out.println("Capacity is valid");
            capacity = cap;
            isCapacityValid = true;
        } else {
            System.out.println("Capacity is not valid");
        }

        if (rating != null && !rating.isEmpty()) {
            System.out.println("Energy Rating is valid");
            energyRating = rating;
            isRatingValid = true;
        } else {
            System.out.println("Energy Rating is not valid");
        }

        if (t != null && !t.isEmpty()) {
            System.out.println("Type is valid");
            type = t;
            isTypeValid = true;
        } else {
            System.out.println("Type is not valid");
        }

        if (col != null && !col.isEmpty()) {
            System.out.println("Color is valid");
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color is not valid");
        }

        if (p != null && !p.isEmpty()) {
            System.out.println("Price is valid");
            price = p;
            isPriceValid = true;
        } else {
            System.out.println("Price is not valid");
        }

        if (inverter != null && !inverter.isEmpty()) {
            System.out.println("Inverter Technology is valid");
            inverterTechnology = inverter;
            isInverterValid = true;
        } else {
            System.out.println("Inverter Technology is not valid");
        }

        if (warranty != null && !warranty.isEmpty()) {
            System.out.println("Warranty Years is valid");
            warrantyYears = warranty;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty Years is not valid");
        }

        if (smart != null && !smart.isEmpty()) {
            System.out.println("Smart Feature is valid");
            smartFeature = smart;
            isSmartValid = true;
        } else {
            System.out.println("Smart Feature is not valid");
        }

        if (isBrandValid && isModelValid && isCapacityValid && isRatingValid && isTypeValid && isColorValid && isPriceValid && isInverterValid && isWarrantyValid && isSmartValid) {
            isRefrigeratorCreated = true;
        }
        return isRefrigeratorCreated;
    }
    public static void getRefrigeratorDetails() {
        System.out.println("Refrigerator created successfully");
        System.out.println("Brand Name : " + brandName);
        System.out.println("Model : " + model);
        System.out.println("Capacity : " + capacity);
        System.out.println("Energy Rating : " + energyRating);
        System.out.println("Type : " + type);
        System.out.println("Color : " + color);
        System.out.println("Price : " + price);
        System.out.println("Inverter Technology : " + inverterTechnology);
        System.out.println("Warranty Years : " + warrantyYears);
        System.out.println("Smart Feature : " + smartFeature);
    }
}