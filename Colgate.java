class Colgate {
    String brand;
    String flavor;
    int weightInGrams;
    int price;
    boolean isWhitening;
    int tubesPerPack;
    int packsAvailable;
    int rating;
    int reviews;
    String manufacturer;
    String country;
    int stock;
    int sold;
    boolean cavityProtection;
    boolean freshBreath;
    int expiryYear;
    int manufactureYear;
    int discount;
    boolean herbal;
    String color;

    Colgate() {
        System.out.println("Default Colgate Constructor Invoked");
    }

    Colgate(String brand, String flavor, int weightInGrams, int price,boolean isWhitening, int tubesPerPack, int packsAvailable,int rating, int reviews, String manufacturer, String country,int stock, int sold, boolean cavityProtection, boolean freshBreath,int expiryYear, int manufactureYear, int discount,boolean herbal, String color) {

        this.brand = brand;
        this.flavor = flavor;
        this.weightInGrams = weightInGrams;
        this.price = price;
        this.isWhitening = isWhitening;
        this.tubesPerPack = tubesPerPack;
        this.packsAvailable = packsAvailable;
        this.rating = rating;
        this.reviews = reviews;
        this.manufacturer = manufacturer;
        this.country = country;
        this.stock = stock;
        this.sold = sold;
        this.cavityProtection = cavityProtection;
        this.freshBreath = freshBreath;
        this.expiryYear = expiryYear;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.herbal = herbal;
        this.color = color;

        System.out.println("Brand:" + brand + " Flavor:" + flavor +" Weight:" + weightInGrams + "g Price:" + price +" Whitening:" + isWhitening +" Tubes:" + tubesPerPack + " Packs:" + packsAvailable +" Rating:" + rating + " Reviews:" + reviews +" Manufacturer:" + manufacturer + " Country:" + country +" Stock:" + stock + " Sold:" + sold +" CavityProtection:" + cavityProtection + " FreshBreath:" + freshBreath +" Expiry:" + expiryYear + " Mfg:" + manufactureYear +" Discount:" + discount + " Herbal:" + herbal +" Color:" + color);
    }
}
