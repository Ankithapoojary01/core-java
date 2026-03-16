class StreetFood {
    String name;
    String type;
    int price;
    int quantity;
    boolean spicy;
    int stock;
    int sold;
    int rating;
    int reviews;
    String city;
    String country;
    boolean veg;
    int shelfLife;
    int itemsAvailable;
    int itemsSold;
    String color;
    int expiryYear;
    int manufactureYear;
    int discount;
    boolean cheeseAdded;

    StreetFood() {
        System.out.println("Default StreetFood Constructor Invoked");
    }

    StreetFood(String name, String type, int price, int quantity,boolean spicy, int stock, int sold, int rating, int reviews,String city, String country, boolean veg,int shelfLife, int itemsAvailable, int itemsSold,String color, int expiryYear, int manufactureYear,int discount, boolean cheeseAdded) {

        this.name = name;
        this.type = type;
        this.price = price;
        this.quantity = quantity;
        this.spicy = spicy;
        this.stock = stock;
        this.sold = sold;
        this.rating = rating;
        this.reviews = reviews;
        this.city = city;
        this.country = country;
        this.veg = veg;
        this.shelfLife = shelfLife;
        this.itemsAvailable = itemsAvailable;
        this.itemsSold = itemsSold;
        this.color = color;
        this.expiryYear = expiryYear;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.cheeseAdded = cheeseAdded;

        System.out.println("Name:" + name + " Type:" + type +" Price:" + price + " Quantity:" + quantity +" Spicy:" + spicy + " Stock:" + stock +" Sold:" + sold + " Rating:" + rating +" Reviews:" + reviews + " City:" + city +" Country:" + country + " Veg:" + veg +" ShelfLife:" + shelfLife +" Available:" + itemsAvailable +" SoldItems:" + itemsSold +" Color:" + color +" Expiry:" + expiryYear +" Mfg:" + manufactureYear +" Discount:" + discount +" Cheese:" + cheeseAdded);
    }
}
