class PVRExecutor {
    public static void main(String[] args) {

        PVR p1 = new PVR("PVR Cinemas", "Mumbai", 10, 150, true, 350.0, "IMAX", true, 2000, "Inox Group", true, 15000.0, "Dolby", 100, true, 500, "Digital", 4.5, true, "www.pvrcinemas.com");
        PVR p2 = new PVR("PVR Orion", "Bangalore", 8, 120, true, 300.0, "3D", true, 2010, "PVR Group", true, 12000.0, "DTS", 80, true, 400, "Digital", 4.3, true, "www.pvrcinemas.com");
        PVR p3 = new PVR("PVR Forum", "Chennai", 6, 100, true, 280.0, "Standard", false, 2005, "PVR Group", true, 10000.0, "Dolby", 60, false, 300, "Digital", 4.0, true, "www.pvrcinemas.com");
        PVR p4 = new PVR("PVR Inorbit", "Hyderabad", 9, 140, true, 320.0, "IMAX", true, 2012, "PVR Group", true, 14000.0, "DTS", 90, true, 450, "Digital", 4.4, true, "www.pvrcinemas.com");
        PVR p5 = new PVR("PVR Ambience", "Delhi", 12, 160, true, 400.0, "3D", true, 2015, "PVR Group", true, 16000.0, "Dolby", 120, true, 600, "Digital", 4.6, true, "www.pvrcinemas.com");
        PVR p6 = new PVR("PVR Phoenix", "Kolkata", 7, 110, true, 290.0, "Standard", false, 2008, "PVR Group", true, 11000.0, "DTS", 70, false, 350, "Digital", 4.1, true, "www.pvrcinemas.com");
        PVR p7 = new PVR("PVR Central", "Pune", 5, 90, true, 250.0, "3D", true, 2007, "PVR Group", true, 9000.0, "Dolby", 50, false, 200, "Digital", 3.9, true, "www.pvrcinemas.com");
        PVR p8 = new PVR("PVR City Center", "Jaipur", 6, 100, true, 270.0, "IMAX", false, 2009, "PVR Group", true, 10000.0, "DTS", 60, true, 250, "Digital", 4.0, true, "www.pvrcinemas.com");
        PVR p9 = new PVR("PVR Wave", "Chandigarh", 8, 130, true, 310.0, "3D", true, 2011, "PVR Group", true, 13000.0, "Dolby", 80, true, 400, "Digital", 4.2, true, "www.pvrcinemas.com");
        PVR p10 = new PVR("PVR Elite", "Bhubaneswar", 4, 80, true, 240.0, "Standard", false, 2013, "PVR Group", true, 8000.0, "Dolby", 40, false, 150, "Digital", 3.8, true, "www.pvrcinemas.com");

        p1.display();
        p2.display();
        p3.display();
        p4.display();
        p5.display();
        p6.display();
        p7.display();
        p8.display();
        p9.display();
        p10.display();
    }
}