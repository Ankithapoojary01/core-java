class Girias {
    static String brand;
    static String model;
    static String type;
    static String capacity;
    static String energyRating;
    static String price;
    static String color;
    static String spinSpeed;
    static String warranty;
    static String isInverterTechnologyAvailable;
    public static boolean createWashingMachine(String b, String m, String t,String c, String eRating,String p, String col,String sSpeed, String w,String inverter) {
        boolean isWashingMachineCreated = false;
        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isTypeValid = false;
        boolean isCapacityValid = false;
        boolean isEnergyRatingValid = false;
        boolean isPriceValid = false;
        boolean isColorValid = false;
        boolean isSpinSpeedValid = false;
        boolean isWarrantyValid = false;
        boolean isInverterValid = false;

        if (b != null && !b.isEmpty()) {
            System.out.println("Brand is valid");
            brand = b;
            isBrandValid = true;
        } else {
            System.out.println("Brand is not valid");
        }

        if (m != null && !m.isEmpty()) {
            System.out.println("Model is valid");
            model = m;
            isModelValid = true;
        } else {
            System.out.println("Model is not valid");
        }

        if (t != null && !t.isEmpty()) {
            System.out.println("Type is valid");
            type = t;
            isTypeValid = true;
        } else {
            System.out.println("Type is not valid");
        }

        if (c != null && !c.isEmpty()) {
            System.out.println("Capacity is valid");
            capacity = c;
            isCapacityValid = true;
        } else {
            System.out.println("Capacity is not valid");
        }

        if (eRating != null && !eRating.isEmpty()) {
            System.out.println("Energy Rating is valid");
            energyRating = eRating;
            isEnergyRatingValid = true;
        } else {
            System.out.println("Energy Rating is not valid");
        }

        if (p != null && !p.isEmpty()) {
            System.out.println("Price is valid");
            price = p;
            isPriceValid = true;
        } else {
            System.out.println("Price is not valid");
        }

        if (col != null && !col.isEmpty()) {
            System.out.println("Color is valid");
            color = col;
            isColorValid = true;
        } else {
            System.out.println("Color is not valid");
        }

        if (sSpeed != null && !sSpeed.isEmpty()) {
            System.out.println("Spin Speed is valid");
            spinSpeed = sSpeed;
            isSpinSpeedValid = true;
        } else {
            System.out.println("Spin Speed is not valid");
        }

        if (w != null && !w.isEmpty()) {
            System.out.println("Warranty is valid");
            warranty = w;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty is not valid");
        }

        if (inverter != null && !inverter.isEmpty()) {
            System.out.println("Inverter Technology option is valid");
            isInverterTechnologyAvailable = inverter;
            isInverterValid = true;
        } else {
            System.out.println("Inverter Technology option is not valid");
        }

        if (isBrandValid && isModelValid && isTypeValid && isCapacityValid && isEnergyRatingValid && isPriceValid && isColorValid && isSpinSpeedValid && isWarrantyValid && isInverterValid) {
            isWashingMachineCreated = true;
        }
        return isWashingMachineCreated;
    }
    public static void getWashingMachineDetails() {
        System.out.println("Washing Machine created successfully");
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Type : " + type);
        System.out.println("Capacity : " + capacity);
        System.out.println("Energy Rating : " + energyRating);
        System.out.println("Price : " + price);
        System.out.println("Color : " + color);
        System.out.println("Spin Speed : " + spinSpeed);
        System.out.println("Warranty : " + warranty);
        System.out.println("Inverter Technology Available : " + isInverterTechnologyAvailable);
    }
}