class Locker {
    String brand;
    String material;
    int price;
    int capacity;
    boolean digitalLock;
    int stock;
    int sold;
    int rating;
    int reviews;
    String manufacturer;
    String country;
    boolean fireResistant;
    int warrantyYears;
    int lockersAvailable;
    int lockersSold;
    String color;
    int expiryYear;
    int manufactureYear;
    int discount;
    boolean waterproof;

    Locker() {
        System.out.println("Default Locker Constructor Invoked");
    }

    Locker(String brand, String material, int price, int capacity,boolean digitalLock, int stock, int sold, int rating, int reviews,String manufacturer, String country, boolean fireResistant,int warrantyYears, int lockersAvailable, int lockersSold,String color, int expiryYear, int manufactureYear,int discount, boolean waterproof) {

        this.brand = brand;
        this.material = material;
        this.price = price;
        this.capacity = capacity;
        this.digitalLock = digitalLock;
        this.stock = stock;
        this.sold = sold;
        this.rating = rating;
        this.reviews = reviews;
        this.manufacturer = manufacturer;
        this.country = country;
        this.fireResistant = fireResistant;
        this.warrantyYears = warrantyYears;
        this.lockersAvailable = lockersAvailable;
        this.lockersSold = lockersSold;
        this.color = color;
        this.expiryYear = expiryYear;
        this.manufactureYear = manufactureYear;
        this.discount = discount;
        this.waterproof = waterproof;

        System.out.println("Brand:" + brand + " Material:" + material +" Price:" + price + " Capacity:" + capacity +" DigitalLock:" + digitalLock + " Stock:" + stock +" Sold:" + sold + " Rating:" + rating +" Reviews:" + reviews + " Manufacturer:" + manufacturer +" Country:" + country + " FireResistant:" + fireResistant +" Warranty:" + warrantyYears +" Available:" + lockersAvailable +" SoldLockers:" + lockersSold +" Color:" + color +" Expiry:" + expiryYear +" Mfg:" + manufactureYear +" Discount:" + discount +" Waterproof:" + waterproof);
    }
}
