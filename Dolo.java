class Dolo {
    String brand;
    String composition;
    int dosageMg;
    int price;
    boolean prescriptionRequired;
    int tabletsPerStrip;
    int stripsAvailable;
    int rating;
    int reviews;
    String manufacturer;
    String country;
    int stock;
    int sold;
    boolean feverRelief;
    boolean painRelief;
    int expiryYear;
    int manufactureYear;
    int discount;
    boolean sugarFree;
    String color;

    Dolo() {
        System.out.println("Default Dolo Constructor Invoked");
    }

    Dolo(String brand, String composition, int dosageMg, int price,
         boolean prescriptionRequired, int tabletsPerStrip, int stripsAvailable,
         int rating, int reviews, String manufacturer, String country,
         int stock, int sold, boolean feverRelief, boolean painRelief,
         int expiryYear, int manufactureYear, int discount,
         boolean sugarFree, String color) {

        this.brand = brand;
        this.composition = composition;
        this.dosageMg = dosageMg;
        this.price = price;
        this.prescriptionRequired = prescriptionRequired;
        this.tabletsPerStrip = tabletsPerStrip;
        this.stripsAvailable = stripsAvailable;
        this.rating = rating;
        this.reviews = reviews;
        this.manufacturer = manufacturer;
        this.country = country;
        this.stock = stock;
        this.sold = sold;
        this.feverRelief = feverRelief;
        this.painRelief = painRelief;
        this.expiryYear = expiryYear;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.sugarFree = sugarFree;
        this.color = color;

        System.out.println("Brand:" + brand + " Composition:" + composition +" Dosage:" + dosageMg + "mg Price:" + price +" Prescription:" + prescriptionRequired +" Tablets:" + tabletsPerStrip + " Strips:" + stripsAvailable +" Rating:" + rating + " Reviews:" + reviews +" Manufacturer:" + manufacturer + " Country:" + country +" Stock:" + stock + " Sold:" + sold +" FeverRelief:" + feverRelief + " PainRelief:" + painRelief +" Expiry:" + expiryYear + " Mfg:" + manufactureYear +" Discount:" + discount + " SugarFree:" + sugarFree +" Color:" + color);
    }
}
