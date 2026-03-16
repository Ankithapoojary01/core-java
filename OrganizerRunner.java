class OrganizerRunner {
    public static void main(String[] args) {

        Organizer o1 = new Organizer("TechCorp", "Company", "Alice", "alice@techcorp.com", "+123456789", "New York", "USA", 300, true, true, 5000000, "REG123", "www.techcorp.com", 2005, false, "@techcorp", true, "Technology", 10, "Leading tech company");
        Organizer o2 = new Organizer("EduGlobal", "NGO", "Bob", "bob@eduglobal.org", "+987654321", "London", "UK", 50, true, true, 200000, "REG456", "www.eduglobal.org", 2010, true, "@eduglobal", false, "Education", 5, "Non-profit educational NGO");
        Organizer o3 = new Organizer("InnovateX", "Startup", "Carol", "carol@innovatex.com", "+1122334455", "Berlin", "Germany", 100, true, true, 1000000, "REG789", "www.innovatex.com", 2015, false, "@innovatex", true, "Tech", 3, "Innovation driven startup");
        Organizer o4 = new Organizer("HealthPlus", "Company", "David", "david@healthplus.com", "+9988776655", "Sydney", "Australia", 200, true, true, 2500000, "REG321", "www.healthplus.com", 2008, false, "@healthplus", false, "Healthcare", 7, "Leading healthcare solutions");
        Organizer o5 = new Organizer("GreenEarth", "NGO", "Emma", "emma@greenearth.org", "+4455667788", "Amsterdam", "Netherlands", 60, true, true, 300000, "REG654", "www.greenearth.org", 2012, true, "@greenearth", true, "Environment", 4, "Environmental NGO promoting sustainability");
        Organizer o6 = new Organizer("EduTech", "Company", "Frank", "frank@edutech.com", "+6677889900", "Toronto", "Canada", 150, true, true, 1200000, "REG987", "www.edutech.com", 2014, false, "@edutech", true, "Education", 6, "Educational technology solutions");
        Organizer o7 = new Organizer("BuildSmart", "Company", "Grace", "grace@buildsmart.com", "+5544332211", "Singapore", "Singapore", 250, true, true, 4000000, "REG159", "www.buildsmart.com", 2006, false, "@buildsmart", true, "Construction", 12, "Smart construction solutions");
        Organizer o8 = new Organizer("FoodForAll", "NGO", "Henry", "henry@foodforall.org", "+3344556677", "Paris", "France", 80, true, true, 150000, "REG753", "www.foodforall.org", 2011, true, "@foodforall", false, "Charity", 5, "Providing food to communities");
        Organizer o9 = new Organizer("NextGen", "Startup", "Isabel", "isabel@nextgen.com", "+2233445566", "Tokyo", "Japan", 120, true, true, 900000, "REG852", "www.nextgen.com", 2016, false, "@nextgen", true, "Tech", 2, "Next generation tech solutions");
        Organizer o10 = new Organizer("MediCare", "Company", "Jack", "jack@medicare.com", "+1122446688", "Dubai", "UAE", 180, true, true, 2200000, "REG963", "www.medicare.com", 2009, false, "@medicare", false, "Healthcare", 8, "Comprehensive healthcare services");

        o1.display();
        o2.display();
        o3.display();
        o4.display();
        o5.display();
        o6.display();
        o7.display();
        o8.display();
        o9.display();
        o10.display();
    }
}