class Airbag {
    String brand;
    String type;
    int capacity;
    int price;
    boolean isReusable;
    int unitsPerPack;
    int packsAvailable;
    int rating;
    int reviews;
    String manufacturer;
    String country;
    int stock;
    int sold;
    boolean safetyCertified;
    boolean automaticDeploy;
    int expiryYear;
    int manufactureYear;
    int discount;
    boolean lightweight;
    String color;

    Airbag() {
        System.out.println("Default Airbag Constructor Invoked");
    }

    Airbag(String brand, String type, int capacity, int price,boolean isReusable, int unitsPerPack, int packsAvailable,int rating, int reviews, String manufacturer, String country,int stock, int sold, boolean safetyCertified, boolean automaticDeploy,int expiryYear, int manufactureYear, int discount,boolean lightweight, String color) {

        this.brand = brand;
        this.type = type;
        this.capacity = capacity;
        this.price = price;
        this.isReusable = isReusable;
        this.unitsPerPack = unitsPerPack;
        this.packsAvailable = packsAvailable;
        this.rating = rating;
        this.reviews = reviews;
        this.manufacturer = manufacturer;
        this.country = country;
        this.stock = stock;
        this.sold = sold;
        this.safetyCertified = safetyCertified;
        this.automaticDeploy = automaticDeploy;
        this.expiryYear = expiryYear;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.lightweight = lightweight;
        this.color = color;

        System.out.println("Brand:" + brand + " Type:" + type +" Capacity:" + capacity + " Price:" + price +" Reusable:" + isReusable +" Units:" + unitsPerPack + " Packs:" + packsAvailable +" Rating:" + rating + " Reviews:" + reviews +" Manufacturer:" + manufacturer + " Country:" + country +" Stock:" + stock + " Sold:" + sold +" Certified:" + safetyCertified + " AutoDeploy:" + automaticDeploy +" Expiry:" + expiryYear + " Mfg:" + manufactureYear +" Discount:" + discount + " Lightweight:" + lightweight +" Color:" + color);
    }
}

