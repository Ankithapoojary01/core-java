class Bakery {
    String name;
    String location;
    String owner;
    int establishedYear;
    int employees;
    boolean vegOnly;
    int dailyCustomers;
    int cakesSold;
    int breadsSold;
    int pastriesSold;
    int revenue;
    String specialty;
    String country;
    int rating;
    int reviews;
    String openingTime;
    String closingTime;
    boolean homeDelivery;
    int branches;
    boolean onlineOrder;

    Bakery() {
        System.out.println("Default Bakery Constructor Invoked");
    }

    Bakery(String name, String location, String owner, int establishedYear, int employees,boolean vegOnly, int dailyCustomers, int cakesSold, int breadsSold,int pastriesSold, int revenue, String specialty, String country,int rating, int reviews, String openingTime, String closingTime,boolean homeDelivery, int branches, boolean onlineOrder) {

        this.name = name;
        this.location = location;
        this.owner = owner;
        this.establishedYear = establishedYear;
        this.employees = employees;
        this.vegOnly = vegOnly;
        this.dailyCustomers = dailyCustomers;
        this.cakesSold = cakesSold;
        this.breadsSold = breadsSold;
        this.pastriesSold = pastriesSold;
        this.revenue = revenue;
        this.specialty = specialty;
        this.country = country;
        this.rating = rating;
        this.reviews = reviews;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
        this.homeDelivery = homeDelivery;
        this.branches = branches;
        this.onlineOrder = onlineOrder;

        System.out.println("Name:" + name + " Location:" + location +" Owner:" + owner + " Year:" + establishedYear +" Employees:" + employees + " VegOnly:" + vegOnly +" Customers:" + dailyCustomers + " Cakes:" + cakesSold +" Breads:" + breadsSold + " Pastries:" + pastriesSold +" Revenue:" + revenue + " Specialty:" + specialty +" Country:" + country + " Rating:" + rating +" Reviews:" + reviews + " Open:" + openingTime +" Close:" + closingTime + " Delivery:" + homeDelivery +" Branches:" + branches + " Online:" + onlineOrder);

    }
}