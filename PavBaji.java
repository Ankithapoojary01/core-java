class PavBaji {
    String hotelName;
    String type;
    int price;
    int quantity;
    boolean butterUsed;
    int stock;
    int sold;
    int rating;
    int reviews;
    String city;
    String country;
    boolean spicy;
    int shelfLife;
    int platesAvailable;
    int platesSold;
    String color;
    int expiryYear;
    int manufactureYear;
    int discount;
    boolean cheeseAdded;

    PavBaji() {
        System.out.println("Default PavBaji Constructor Invoked");
    }

    PavBaji(String hotelName, String type, int price, int quantity,boolean butterUsed, int stock, int sold, int rating, int reviews,String city, String country, boolean spicy,int shelfLife, int platesAvailable, int platesSold,String color, int expiryYear, int manufactureYear,int discount, boolean cheeseAdded) {

        this.hotelName = hotelName;
        this.type = type;
        this.price = price;
        this.quantity = quantity;
        this.butterUsed = butterUsed;
        this.stock = stock;
        this.sold = sold;
        this.rating = rating;
        this.reviews = reviews;
        this.city = city;
        this.country = country;
        this.spicy = spicy;
        this.shelfLife = shelfLife;
        this.platesAvailable = platesAvailable;
        this.platesSold = platesSold;
        this.color = color;
        this.expiryYear = expiryYear;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.cheeseAdded = cheeseAdded;

        System.out.println("Hotel:" + hotelName + " Type:" + type +" Price:" + price + " Quantity:" + quantity +" Butter:" + butterUsed + " Stock:" + stock +" Sold:" + sold + " Rating:" + rating +" Reviews:" + reviews + " City:" + city +" Country:" + country + " Spicy:" + spicy +" ShelfLife:" + shelfLife +" Available:" + platesAvailable +" SoldPlates:" + platesSold +" Color:" + color +" Expiry:" + expiryYear +" Mfg:" + manufactureYear +" Discount:" + discount +" Cheese:" + cheeseAdded);
    }
}
