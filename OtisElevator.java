class OtisElevator {
    static String companyName;
    static String model;
    static String capacity;
    static String speed;
    static String type;
    static String floorCount;
    static String warrantyYears;
    public static boolean createElevator(String cName, String m, String cap,String sp, String t, String floors,String warranty) {
        boolean isElevatorCreated = false;
        boolean isCompanyValid = false;
        boolean isModelValid = false;
        boolean isCapacityValid = false;
        boolean isSpeedValid = false;
        boolean isTypeValid = false;
        boolean isFloorValid = false;
        boolean isWarrantyValid = false;

        if (cName != null && !cName.isEmpty()) {
            System.out.println("Company Name is valid");
            companyName = cName;
            isCompanyValid = true;
        } else {
            System.out.println("Company Name is not valid");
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

        if (sp != null && !sp.isEmpty()) {
            System.out.println("Speed is valid");
            speed = sp;
            isSpeedValid = true;
        } else {
            System.out.println("Speed is not valid");
        }

        if (t != null && !t.isEmpty()) {
            System.out.println("Type is valid");
            type = t;
            isTypeValid = true;
        } else {
            System.out.println("Type is not valid");
        }

        if (floors != null && !floors.isEmpty()) {
            System.out.println("Floor Count is valid");
            floorCount = floors;
            isFloorValid = true;
        } else {
            System.out.println("Floor Count is not valid");
        }

        if (warranty != null && !warranty.isEmpty()) {
            System.out.println("Warranty Years is valid");
            warrantyYears = warranty;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty Years is not valid");
        }

        if (isCompanyValid && isModelValid && isCapacityValid && isSpeedValid && isTypeValid && isFloorValid && isWarrantyValid) {
            isElevatorCreated = true;
        }
        return isElevatorCreated;
    }
    public static void getElevatorDetails() {
        System.out.println("Elevator created successfully");
        System.out.println("Company Name : " + companyName);
        System.out.println("Model : " + model);
        System.out.println("Capacity : " + capacity);
        System.out.println("Speed : " + speed);
        System.out.println("Type : " + type);
        System.out.println("Floor Count : " + floorCount);
        System.out.println("Warranty Years : " + warrantyYears);
    }
}