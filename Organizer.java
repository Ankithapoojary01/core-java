class Organizer {
    String name;
    String type; 
    String contactPerson;
    String contactEmail;
    String contactPhone;
    String city;
    String country;
    int employeeCount;
    boolean registered;
    boolean verified;
    double revenue;
    String registrationId;
    String website;
    int yearEstablished;
    boolean nonProfit;
    String socialMediaHandle;
    boolean international;
    String industry;
    int awardsCount;
    String description;

    Organizer(String name, String type, String contactPerson, String contactEmail, String contactPhone,String city, String country, int employeeCount, boolean registered, boolean verified, double revenue,String registrationId, String website, int yearEstablished, boolean nonProfit, String socialMediaHandle,boolean international, String industry, int awardsCount, String description) {

        this.name = name;
        this.type = type;
        this.contactPerson = contactPerson;
        this.contactEmail = contactEmail;
        this.contactPhone = contactPhone;
        this.city = city;
        this.country = country;
        this.employeeCount = employeeCount;
        this.registered = registered;
        this.verified = verified;
        this.revenue = revenue;
        this.registrationId = registrationId;
        this.website = website;
        this.yearEstablished = yearEstablished;
        this.nonProfit = nonProfit;
        this.socialMediaHandle = socialMediaHandle;
        this.international = international;
        this.industry = industry;
        this.awardsCount = awardsCount;
        this.description = description;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Contact Person: " + contactPerson);
        System.out.println("Email: " + contactEmail);
        System.out.println("Phone: " + contactPhone);
        System.out.println("City: " + city);
        System.out.println("Country: " + country);
        System.out.println("Employee Count: " + employeeCount);
        System.out.println("Registered: " + registered);
        System.out.println("Verified: " + verified);
        System.out.println("Revenue: " + revenue);
        System.out.println("Registration ID: " + registrationId);
        System.out.println("Website: " + website);
        System.out.println("Year Established: " + yearEstablished);
        System.out.println("Non-Profit: " + nonProfit);
        System.out.println("Social Media: " + socialMediaHandle);
        System.out.println("International: " + international);
        System.out.println("Industry: " + industry);
        System.out.println("Awards Count: " + awardsCount);
        System.out.println("Description: " + description);

    }
}