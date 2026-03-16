class Oil {
    String brand;
    String type;
    int quantityLitres;
    int price;
    boolean edible;
    int stock;
    int sold;
    int rating;
    int reviews;
    String manufacturer;
    String country;
    boolean organic;
    int shelfLife;
    int bottlesAvailable;
    int bottlesSold;
    String packaging;
    int expiryYear;
    int manufactureYear;
    int discount;
    boolean coldPressed;

    Oil() {
        System.out.println("Default Oil Constructor Invoked");
    }

    Oil(String brand, String type, int quantityLitres, int price,boolean edible, int stock, int sold, int rating, int reviews,String manufacturer, String country, boolean organic,int shelfLife, int bottlesAvailable, int bottlesSold,String packaging, int expiryYear, int manufactureYear,int discount, boolean coldPressed) {

        this.brand = brand;
        this.type = type;
        this.quantityLitres = quantityLitres;
        this.price = price;
        this.edible = edible;
        this.stock = stock;
        this.sold = sold;
        this.rating = rating;
        this.reviews = reviews;
        this.manufacturer = manufacturer;
        this.country = country;
        this.organic = organic;
        this.shelfLife = shelfLife;
        this.bottlesAvailable = bottlesAvailable;
        this.bottlesSold = bottlesSold;
        this.packaging = packaging;
        this.expiryYear = expiryYear;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.coldPressed = coldPressed;

        System.out.println("Brand:" + brand + " Type:" + type +" Quantity:" + quantityLitres + "L Price:" + price +" Edible:" + edible + " Stock:" + stock +" Sold:" + sold + " Rating:" + rating +" Reviews:" + reviews + " Manufacturer:" + manufacturer +" Country:" + country + " Organic:" + organic +" ShelfLife:" + shelfLife +" Available:" + bottlesAvailable +" BottlesSold:" + bottlesSold +" Packaging:" + packaging +" Expiry:" + expiryYear +" Mfg:" + manufactureYear +" Discount:" + discount +" ColdPressed:" + coldPressed);
    }
}
