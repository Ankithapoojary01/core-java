class OfficeExecutor {
    public static void main(String[] args) {

        Office o1 = new Office("TechCorp HQ", "San Francisco", "USA", 12, 5000.0, 300, true, true, true, true, "Corporate", 50000, 10, 5, true, true, "Concrete", 2005, true, "Alice Johnson");
        Office o2 = new Office("Innovate Labs", "London", "UK", 8, 3000.0, 150, true, true, false, true, "Startup", 20000, 5, 2, true, true, "Steel", 2012, true, "Bob Smith");
        Office o3 = new Office("GreenWorks", "Berlin", "Germany", 10, 4000.0, 200, true, true, true, true, "Corporate", 35000, 7, 3, true, true, "Glass & Steel", 2010, true, "Clara Müller");
        Office o4 = new Office("NextGen Co-working", "New York", "USA", 5, 2500.0, 100, false, true, false, true, "Co-working", 15000, 3, 1, false, true, "Concrete", 2018, true, "David Lee");
        Office o5 = new Office("AlphaTech", "Tokyo", "Japan", 15, 6000.0, 400, true, true, true, true, "Corporate", 60000, 12, 6, true, true, "Steel", 2000, true, "Emi Tanaka");
        Office o6 = new Office("Startup Hub", "Bangalore", "India", 6, 2800.0, 120, true, true, false, true, "Startup", 18000, 4, 1, true, true, "Brick", 2015, true, "Fahad Khan");
        Office o7 = new Office("EcoWork", "Amsterdam", "Netherlands", 7, 3200.0, 150, true, true, true, true, "Corporate", 22000, 5, 2, true, true, "Recycled Materials", 2011, true, "Gerrit de Vries");
        Office o8 = new Office("TechNest", "Sydney", "Australia", 9, 4000.0, 200, true, true, true, true, "Corporate", 30000, 6, 3, true, true, "Concrete", 2008, true, "Hannah Brown");
        Office o9 = new Office("InnovHub", "Toronto", "Canada", 8, 3500.0, 180, true, true, true, true, "Startup", 25000, 5, 2, true, true, "Steel", 2014, true, "Ian Thompson");
        Office o10 = new Office("GlobalTech", "Singapore", "Singapore", 12, 5000.0, 300, true, true, true, true, "Corporate", 50000, 10, 5, true, true, "Concrete", 2006, true, "Julia Wong");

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