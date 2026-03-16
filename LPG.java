class LPG {
    String brand;
    String type;
    int weightKg;
    int price;
    boolean subsidy;
    int stock;
    int sold;
    int rating;
    int reviews;
    String distributor;
    String country;
    boolean homeDelivery;
    int deliveryTime;
    int cylindersAvailable;
    int cylindersBooked;
    String bookingMode;
    int expiryYear;
    int manufactureYear;
    int discount;
    boolean safetyCheck;

    LPG() {
        System.out.println("Default LPG Constructor Invoked");
    }

    LPG(String brand, String type, int weightKg, int price,boolean subsidy, int stock, int sold, int rating, int reviews,String distributor, String country, boolean homeDelivery,int deliveryTime, int cylindersAvailable, int cylindersBooked,String bookingMode, int expiryYear, int manufactureYear,int discount, boolean safetyCheck) {

        this.brand = brand;
        this.type = type;
        this.weightKg = weightKg;
        this.price = price;
        this.subsidy = subsidy;
        this.stock = stock;
        this.sold = sold;
        this.rating = rating;
        this.reviews = reviews;
        this.distributor = distributor;
        this.country = country;
        this.homeDelivery = homeDelivery;
        this.deliveryTime = deliveryTime;
        this.cylindersAvailable = cylindersAvailable;
        this.cylindersBooked = cylindersBooked;
        this.bookingMode = bookingMode;
        this.expiryYear = expiryYear;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.safetyCheck = safetyCheck;

        System.out.println("Brand:" + brand + " Type:" + type +" Weight:" + weightKg + "kg Price:" + price +" Subsidy:" + subsidy + " Stock:" + stock +" Sold:" + sold + " Rating:" + rating +" Reviews:" + reviews + " Distributor:" + distributor +" Country:" + country + " Delivery:" + homeDelivery +" DeliveryTime:" + deliveryTime +" Available:" + cylindersAvailable +" Booked:" + cylindersBooked +" Mode:" + bookingMode +" Expiry:" + expiryYear +" Mfg:" + manufactureYear +" Discount:" + discount +" SafetyCheck:" + safetyCheck);
    }
}
