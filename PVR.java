class PVR {
    String name;
    String location;
    int screenCount;
    int seatsPerScreen;
    boolean foodAvailable;
    double ticketPrice;
    String type;
    boolean parkingAvailable;
    int yearEstablished;
    String owner;
    boolean onlineBooking;
    double areaSqFt;
    String soundSystem;
    int staffCount;
    boolean loyaltyProgram;
    int stockSnacks;
    String screenType;
    double rating;
    boolean accessible;
    String website;

    PVR(String name, String location, int screenCount, int seatsPerScreen, boolean foodAvailable,double ticketPrice, String type, boolean parkingAvailable, int yearEstablished,String owner, boolean onlineBooking, double areaSqFt, String soundSystem,int staffCount, boolean loyaltyProgram, int stockSnacks, String screenType,double rating, boolean accessible, String website) {

        this.name = name;
        this.location = location;
        this.screenCount = screenCount;
        this.seatsPerScreen = seatsPerScreen;
        this.foodAvailable = foodAvailable;
        this.ticketPrice = ticketPrice;
        this.type = type;
        this.parkingAvailable = parkingAvailable;
        this.yearEstablished = yearEstablished;
        this.owner = owner;
        this.onlineBooking = onlineBooking;
        this.areaSqFt = areaSqFt;
        this.soundSystem = soundSystem;
        this.staffCount = staffCount;
        this.loyaltyProgram = loyaltyProgram;
        this.stockSnacks = stockSnacks;
        this.screenType = screenType;
        this.rating = rating;
        this.accessible = accessible;
        this.website = website;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Location: " + location);
        System.out.println("Screen Count: " + screenCount);
        System.out.println("Seats per Screen: " + seatsPerScreen);
        System.out.println("Food Available: " + foodAvailable);
        System.out.println("Ticket Price: " + ticketPrice);
        System.out.println("Type: " + type);
        System.out.println("Parking Available: " + parkingAvailable);
        System.out.println("Year Established: " + yearEstablished);
        System.out.println("Owner: " + owner);
        System.out.println("Online Booking: " + onlineBooking);
        System.out.println("Area (sq ft): " + areaSqFt);
        System.out.println("Sound System: " + soundSystem);
        System.out.println("Staff Count: " + staffCount);
        System.out.println("Loyalty Program: " + loyaltyProgram);
        System.out.println("Stock Snacks: " + stockSnacks);
        System.out.println("Screen Type: " + screenType);
        System.out.println("Rating: " + rating);
        System.out.println("Accessible: " + accessible);
        System.out.println("Website: " + website);

    }
}