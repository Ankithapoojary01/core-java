class Education {
    String name;
    String type; 
    String subject;
    String city;
    String country;
    int durationDays;
    int participantCapacity;
    boolean onlineAvailable;
    boolean certificateProvided;
    double fee;
    String targetAudience; 
    int yearHeld;
    String schedule;
    String language;
    boolean freeMaterialsProvided;
    boolean networkingEvent;
    boolean feedbackRequired;
    String contactEmail;
    String website;
    String description;

    Education(String name, String type, String subject, String city, String country, int durationDays,int participantCapacity, boolean onlineAvailable, boolean certificateProvided, double fee,String targetAudience, int yearHeld, String schedule, String language, boolean freeMaterialsProvided,boolean networkingEvent, boolean feedbackRequired, String contactEmail, String website, String description) {

        this.name = name;
        this.type = type;
        this.subject = subject;
        this.city = city;
        this.country = country;
        this.durationDays = durationDays;
        this.participantCapacity = participantCapacity;
        this.onlineAvailable = onlineAvailable;
        this.certificateProvided = certificateProvided;
        this.fee = fee;
        this.targetAudience = targetAudience;
        this.yearHeld = yearHeld;
        this.schedule = schedule;
        this.language = language;
        this.freeMaterialsProvided = freeMaterialsProvided;
        this.networkingEvent = networkingEvent;
        this.feedbackRequired = feedbackRequired;
        this.contactEmail = contactEmail;
        this.website = website;
        this.description = description;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Subject: " + subject);
        System.out.println("City: " + city);
        System.out.println("Country: " + country);
        System.out.println("Duration (Days): " + durationDays);
        System.out.println("Participant Capacity: " + participantCapacity);
        System.out.println("Online Available: " + onlineAvailable);
        System.out.println("Certificate Provided: " + certificateProvided);
        System.out.println("Fee: " + fee);
        System.out.println("Target Audience: " + targetAudience);
        System.out.println("Year Held: " + yearHeld);
        System.out.println("Schedule: " + schedule);
        System.out.println("Language: " + language);
        System.out.println("Free Materials Provided: " + freeMaterialsProvided);
        System.out.println("Networking Event: " + networkingEvent);
        System.out.println("Feedback Required: " + feedbackRequired);
        System.out.println("Contact Email: " + contactEmail);
        System.out.println("Website: " + website);
        System.out.println("Description: " + description);
    }
}