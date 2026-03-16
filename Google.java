class Google {
    String hqLocation; 
    String chiefExecutive; 
    int totalEmployees; 
    double shareValue; 
    String webBrowser;
    int serverCenters; 
    boolean adsEnabled; 
    double annualRevenue; 
    String cloudService; 
    int ytContentCount;
    String deviceModel;
    boolean workspaceAccess; 
    int androidReleaseCount; 
    String aiEngine; 
    double cloudMarketPercent;
    int patentCount; 
    String specialDoodle; 
    boolean fiberNetwork; 
    int globalOffices; 
    String websiteDomain;

    Google(String hqLocation, String chiefExecutive, int totalEmployees, double shareValue, String webBrowser,int serverCenters, boolean adsEnabled, double annualRevenue, String cloudService, int ytContentCount,String deviceModel, boolean workspaceAccess, int androidReleaseCount, String aiEngine, double cloudMarketPercent,int patentCount, String specialDoodle, boolean fiberNetwork, int globalOffices, String websiteDomain) {

        this.hqLocation = hqLocation; 
        this.chiefExecutive = chiefExecutive; 
        this.totalEmployees = totalEmployees;
        this.shareValue = shareValue; 
        this.webBrowser = webBrowser; 
        this.serverCenters = serverCenters;
        this.adsEnabled = adsEnabled; 
        this.annualRevenue = annualRevenue; 
        this.cloudService = cloudService;
        this.ytContentCount = ytContentCount; 
        this.deviceModel = deviceModel; 
        this.workspaceAccess = workspaceAccess;
        this.androidReleaseCount = androidReleaseCount; 
        this.aiEngine = aiEngine; 
        this.cloudMarketPercent = cloudMarketPercent;
        this.patentCount = patentCount; 
        this.specialDoodle = specialDoodle; 
        this.fiberNetwork = fiberNetwork;
        this.globalOffices = globalOffices; 
        this.websiteDomain = websiteDomain;
    }

    void display() {
        System.out.println("HQ Location: " + hqLocation);
        System.out.println("CEO: " + chiefExecutive);
        System.out.println("Total Employees: " + totalEmployees);
        System.out.println("Share Value: " + shareValue);
        System.out.println("Browser: " + webBrowser);
        System.out.println("Server Centers: " + serverCenters);
        System.out.println("Ads Enabled: " + adsEnabled);
        System.out.println("Annual Revenue (B): " + annualRevenue);
        System.out.println("Cloud Service: " + cloudService);
        System.out.println("YouTube Content Count: " + ytContentCount);
        System.out.println("Device Model: " + deviceModel);
        System.out.println("Workspace Access: " + workspaceAccess);
        System.out.println("Android Releases: " + androidReleaseCount);
        System.out.println("AI Engine: " + aiEngine);
        System.out.println("Cloud Market %: " + cloudMarketPercent);
        System.out.println("Patent Count: " + patentCount);
        System.out.println("Special Doodle: " + specialDoodle);
        System.out.println("Fiber Network: " + fiberNetwork);
        System.out.println("Global Offices: " + globalOffices);
        System.out.println("Website Domain: " + websiteDomain);
    }
}