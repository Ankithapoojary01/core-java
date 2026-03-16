class Handwash {
    String brand;
    String fragrance;
    int volume;
    int price;
    boolean antibacterial;
    int shelfLife;
    int rating;
    int reviews;
    String skinType;
    boolean medicated;
    int stock;
    int sold;
    String color;
    String country;
    int discount;
    boolean crueltyFree;
    int batchesProduced;
    String manufactureDate;
    String expiryDate;
    boolean refillAvailable;

    Handwash() {
        System.out.println("Default Handwash Constructor Invoked");
    }

    Handwash(String brand, String fragrance, int volume, int price,boolean antibacterial, int shelfLife, int rating, int reviews,String skinType, boolean medicated, int stock, int sold,String color, String country, int discount, boolean crueltyFree,int batchesProduced, String manufactureDate, String expiryDate,boolean refillAvailable) {

        this.brand = brand;
        this.fragrance = fragrance;
        this.volume = volume;
        this.price = price;
        this.antibacterial = antibacterial;
        this.shelfLife = shelfLife;
        this.rating = rating;
        this.reviews = reviews;
        this.skinType = skinType;
        this.medicated = medicated;
        this.stock = stock;
        this.sold = sold;
        this.color = color;
        this.country = country;
        this.discount = discount;
        this.crueltyFree = crueltyFree;
        this.batchesProduced = batchesProduced;
        this.manufactureDate = manufactureDate;
        this.expiryDate = expiryDate;
        this.refillAvailable = refillAvailable;

        System.out.println("Brand:" + brand + " Fragrance:" + fragrance +" Volume:" + volume + " Price:" + price +" Antibacterial:" + antibacterial +" ShelfLife:" + shelfLife + " Rating:" + rating +" Reviews:" + reviews + " SkinType:" + skinType +" Medicated:" + medicated + " Stock:" + stock +" Sold:" + sold + " Color:" + color +" Country:" + country + " Discount:" + discount +" CrueltyFree:" + crueltyFree +" Batches:" + batchesProduced +" Mfg:" + manufactureDate + " Exp:" + expiryDate +" Refill:" + refillAvailable);
    }
}
