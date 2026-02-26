class Nixon {
    static String brand;
    static String model;
    static String color;
    static String price;
    static String megapixel;
    static String lensType;
    static String sensorType;
    static String isWifiAvailable;
    static String isVideoRecordingAvailable;
    static String warrantyYears;
    public static boolean createCamera(String b, String m, String c, String p,String mp, String lType, String sType,String wifi, String video, String warranty) {
        boolean isCameraCreated = false;
        boolean isBrandValid = false;
        boolean isModelValid = false;
        boolean isColorValid = false;
        boolean isPriceValid = false;
        boolean isMegapixelValid = false;
        boolean isLensTypeValid = false;
        boolean isSensorTypeValid = false;
        boolean isWifiValid = false;
        boolean isVideoValid = false;
        boolean isWarrantyValid = false;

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

        if (c != null && !c.isEmpty()) {
            System.out.println("Color is valid");
            color = c;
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

        if (mp != null && !mp.isEmpty()) {
            System.out.println("Megapixel is valid");
            megapixel = mp;
            isMegapixelValid = true;
        } else {
            System.out.println("Megapixel is not valid");
        }

        if (lType != null && !lType.isEmpty()) {
            System.out.println("Lens Type is valid");
            lensType = lType;
            isLensTypeValid = true;
        } else {
            System.out.println("Lens Type is not valid");
        }

        if (sType != null && !sType.isEmpty()) {
            System.out.println("Sensor Type is valid");
            sensorType = sType;
            isSensorTypeValid = true;
        } else {
            System.out.println("Sensor Type is not valid");
        }

        if (wifi != null && !wifi.isEmpty()) {
            System.out.println("WiFi option is valid");
            isWifiAvailable = wifi;
            isWifiValid = true;
        } else {
            System.out.println("WiFi option is not valid");
        }

        if (video != null && !video.isEmpty()) {
            System.out.println("Video Recording option is valid");
            isVideoRecordingAvailable = video;
            isVideoValid = true;
        } else {
            System.out.println("Video Recording option is not valid");
        }

        if (warranty != null && !warranty.isEmpty()) {
            System.out.println("Warranty is valid");
            warrantyYears = warranty;
            isWarrantyValid = true;
        } else {
            System.out.println("Warranty is not valid");
        }

        if (isBrandValid == true && isModelValid == true && isColorValid == true && isPriceValid == true && isMegapixelValid == true && isLensTypeValid == true && isSensorTypeValid == true && isWifiValid == true && isVideoValid == true && isWarrantyValid == true) {
            isCameraCreated = true;
        }
        return isCameraCreated;
    }
    public static void getCameraDetails() {
        System.out.println("The Camera is created successfully");
        System.out.println("Brand : " + brand);
        System.out.println("Model : " + model);
        System.out.println("Color : " + color);
        System.out.println("Price : " + price);
        System.out.println("Megapixel : " + megapixel);
        System.out.println("Lens Type : " + lensType);
        System.out.println("Sensor Type : " + sensorType);
        System.out.println("WiFi Available : " + isWifiAvailable);
        System.out.println("Video Recording Available : " + isVideoRecordingAvailable);
        System.out.println("Warranty Years : " + warrantyYears);
    }
}