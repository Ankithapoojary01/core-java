class PSFive {
    static String brandName;
    static String modelName;
    static String storageCapacity;    
    static String color;
    static String price;
    static String isDigitalEdition;   
    static String hasDiscDrive;     
    static String warrantyYears;
    public static boolean createConsole(String brand, String model,String storage, String col,String p, String digital,String disc, String warranty) {
        boolean isConsoleCreated = false;
        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isStorageValid = false;
        boolean isColorValid = false;
        boolean isPriceValid = false;
        boolean isDigitalValid = false;
        boolean isDiscValid = false;
        boolean isWarrantyValid = false;

        if (brand != null && !brand.isEmpty()) {
            System.out.println("Brand Name is valid");
            brandName = brand;
            isBrandValid = true;
        } else {
            System.out.println("Brand Name is not valid");
        }

        if (model != null && !model.isEmpty()) {
            System.out.println("Model Name is valid");
            modelName = model;
            isModelValid = true;
        } else {
            System.out.println("Model Name is not valid");
        }

        if (storage != null && !storage.isEmpty()) {
            System.out.println("Storage Capacity is valid");
            storageCapacity = storage;
            isStorageValid = true;
        } else {
            System.out.println("Storage Capacity is not valid");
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

        if (digital != null && !digital.isEmpty()) {
            System.out.println("Digital Edition info is valid");
            isDigitalEdition = digital;
            isDigitalValid = true;
        } else {
            System.out.println("Digital Edition info is not valid");
        }

        if (disc != null && !disc.isEmpty()) {
            System.out.println("Disc Drive info is valid");
            hasDiscDrive = disc;
            isDiscValid = true;
        } else {
            System.out.println("Disc Drive info is not valid");
        }

        if (warranty != null && !warranty.isEmpty()) {
            System.out.println("Warranty info is valid");
            warrantyYears = warranty;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty info is not valid");
        }

        if (isBrandValid && isModelValid && isStorageValid && isColorValid && isPriceValid && isDigitalValid && isDiscValid && isWarrantyValid) {
            isConsoleCreated = true;
        }
        return isConsoleCreated;
    }
    public static void getConsole() {
        System.out.println("PS5 Console created successfully");
        System.out.println("Brand Name : " + brandName);
        System.out.println("Model Name : " + modelName);
        System.out.println("Storage Capacity : " + storageCapacity);
        System.out.println("Color : " + color);
        System.out.println("Price : " + price);
        System.out.println("Digital Edition : " + isDigitalEdition);
        System.out.println("Disc Drive : " + hasDiscDrive);
        System.out.println("Warranty Years : " + warrantyYears);
    }
}