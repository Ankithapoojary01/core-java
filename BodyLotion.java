class BodyLotion {
    String brand;
    String type;
    String fragrance;
    int volume;
    int price;
    boolean organic;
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

    BodyLotion() {
        System.out.println("Default BodyLotion Constructor Invoked");
    }

    BodyLotion(String brand, String type, String fragrance, int volume, int price,boolean organic, int shelfLife, int rating, int reviews,String skinType, boolean medicated, int stock, int sold,String color, String country, int discount, boolean crueltyFree,int batchesProduced, String manufactureDate, String expiryDate) {

        this.brand = brand;
        this.type = type;
        this.fragrance = fragrance;
        this.volume = volume;
        this.price = price;
        this.organic = organic;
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

        System.out.println("Brand:" + brand + " Type:" + type + " Fragrance:" + fragrance +" Volume:" + volume + " Price:" + price + " Organic:" + organic + " ShelfLife:" + shelfLife + " Rating:" + rating + " Reviews:" + reviews +" SkinType:" + skinType + " Medicated:" + medicated +" Stock:" + stock + " Sold:" + sold + " Color:" + color +" Country:" + country + " Discount:" + discount +" CrueltyFree:" + crueltyFree + " Batches:" + batchesProduced +" Mfg:" + manufactureDate + " Exp:" + expiryDate);
    }
}
