class Office {
    String name;
    String locationCity;
    String locationCountry;
    int floorCount;
    double totalAreaSqM;
    int employeeCapacity;
    boolean parkingAvailable;
    boolean cafeteriaAvailable;
    boolean gymAvailable;
    boolean wifiAvailable;
    String officeType; 
    double rentPerMonth;
    int meetingRooms;
    int conferenceRooms;
    boolean securityAvailable;
    boolean receptionAvailable;
    String buildingMaterial;
    int yearEstablished;
    boolean ecoFriendly;
    String managerName;

    Office(String name, String locationCity, String locationCountry, int floorCount, double totalAreaSqM,int employeeCapacity, boolean parkingAvailable, boolean cafeteriaAvailable, boolean gymAvailable,boolean wifiAvailable, String officeType, double rentPerMonth, int meetingRooms, int conferenceRooms,boolean securityAvailable, boolean receptionAvailable, String buildingMaterial, int yearEstablished,boolean ecoFriendly, String managerName) {

        this.name = name;
        this.locationCity = locationCity;
        this.locationCountry = locationCountry;
        this.floorCount = floorCount;
        this.totalAreaSqM = totalAreaSqM;
        this.employeeCapacity = employeeCapacity;
        this.parkingAvailable = parkingAvailable;
        this.cafeteriaAvailable = cafeteriaAvailable;
        this.gymAvailable = gymAvailable;
        this.wifiAvailable = wifiAvailable;
        this.officeType = officeType;
        this.rentPerMonth = rentPerMonth;
        this.meetingRooms = meetingRooms;
        this.conferenceRooms = conferenceRooms;
        this.securityAvailable = securityAvailable;
        this.receptionAvailable = receptionAvailable;
        this.buildingMaterial = buildingMaterial;
        this.yearEstablished = yearEstablished;
        this.ecoFriendly = ecoFriendly;
        this.managerName = managerName;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("City: " + locationCity);
        System.out.println("Country: " + locationCountry);
        System.out.println("Floor Count: " + floorCount);
        System.out.println("Total Area (sq.m): " + totalAreaSqM);
        System.out.println("Employee Capacity: " + employeeCapacity);
        System.out.println("Parking Available: " + parkingAvailable);
        System.out.println("Cafeteria Available: " + cafeteriaAvailable);
        System.out.println("Gym Available: " + gymAvailable);
        System.out.println("WiFi Available: " + wifiAvailable);
        System.out.println("Office Type: " + officeType);
        System.out.println("Rent per Month: " + rentPerMonth);
        System.out.println("Meeting Rooms: " + meetingRooms);
        System.out.println("Conference Rooms: " + conferenceRooms);
        System.out.println("Security Available: " + securityAvailable);
        System.out.println("Reception Available: " + receptionAvailable);
        System.out.println("Building Material: " + buildingMaterial);
        System.out.println("Year Established: " + yearEstablished);
        System.out.println("Eco Friendly: " + ecoFriendly);
        System.out.println("Manager Name: " + managerName);

    }
}