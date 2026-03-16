class IronBox {
    String brand;
    String type;
    String color;
    int powerWatts;
    int price;
    boolean steam;
    int temperatureLevels;
    int weight;
    int rating;
    int reviews;
    String soleplateType;
    boolean autoShutoff;
    int cordLength;
    int waterTankCapacity;
    String country;
    int warrantyYears;
    boolean cordless;
    int stock;
    int sold;
    String manufactureDate;

    IronBox() {
        System.out.println("Default IronBox Constructor Invoked");
    }

    IronBox(String brand, String type, String color, int powerWatts, int price,
            boolean steam, int temperatureLevels, int weight, int rating, int reviews,
            String soleplateType, boolean autoShutoff, int cordLength, int waterTankCapacity,
            String country, int warrantyYears, boolean cordless, int stock, int sold,
            String manufactureDate) {

        this.brand = brand;
        this.type = type;
        this.color = color;
        this.powerWatts = powerWatts;
        this.price = price;
        this.steam = steam;
        this.temperatureLevels = temperatureLevels;
        this.weight = weight;
        this.rating = rating;
        this.reviews = reviews;
        this.soleplateType = soleplateType;
        this.autoShutoff = autoShutoff;
        this.cordLength = cordLength;
        this.waterTankCapacity = waterTankCapacity;
        this.country = country;
        this.warrantyYears = warrantyYears;
        this.cordless = cordless;
        this.stock = stock;
        this.sold = sold;
        this.manufactureDate = manufactureDate;

        System.out.println("Brand:" + brand + " Type:" + type + " Color:" + color +" Power:" + powerWatts + " Price:" + price + " Steam:" + steam +" TempLevels:" + temperatureLevels + " Weight:" + weight +" Rating:" + rating + " Reviews:" + reviews +" Soleplate:" + soleplateType + " AutoOff:" + autoShutoff +" CordLength:" + cordLength + " Tank:" + waterTankCapacity +" Country:" + country + " Warranty:" + warrantyYears +" Cordless:" + cordless + " Stock:" + stock +" Sold:" + sold + " Mfg:" + manufactureDate);
    }
}

