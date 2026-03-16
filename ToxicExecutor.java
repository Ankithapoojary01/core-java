class ToxicExecutor {
    public static void main(String[] args) {

        Toxic t1 = new Toxic("Sulfuric Acid", "Acid", "Colorless", 5.0, 9.5, "India", true, "Liquid", 25, "ChemCorp", false, 1.0, "Drum", 365, "A", true, 50, "Pungent", 98.0, 4.5);
        Toxic t2 = new Toxic("Ammonia", "Base", "Colorless", 3.0, 8.0, "USA", true, "Gas", -33, "GasTech", true, 11.5, "Cylinder", 180, "B", true, 40, "Sharp", 96.0, 4.2);
        Toxic t3 = new Toxic("Chlorine", "Halogen", "Greenish", 2.5, 9.0, "Germany", true, "Gas", -34, "EuroChem", true, 7.0, "Cylinder", 200, "A", true, 30, "Strong", 97.5, 4.3);
        Toxic t4 = new Toxic("Mercury", "Metal", "Silver", 1.0, 10.0, "China", true, "Liquid", 20, "MetalWorks", false, 7.0, "Bottle", 500, "A+", true, 20, "Odorless", 99.0, 4.6);
        Toxic t5 = new Toxic("Lead", "Metal", "Grey", 4.0, 8.5, "Australia", true, "Solid", 25, "MineCorp", false, 7.0, "Block", 600, "B", true, 60, "None", 95.0, 4.0);
        Toxic t6 = new Toxic("Hydrochloric Acid", "Acid", "Clear", 6.0, 9.2, "India", true, "Liquid", 25, "LabChem", false, 1.5, "Can", 300, "A", true, 70, "Irritating", 98.5, 4.4);
        Toxic t7 = new Toxic("Sodium Cyanide", "Salt", "White", 2.0, 10.0, "South Africa", true, "Solid", 20, "ToxicLabs", false, 10.0, "Box", 365, "A+", true, 25, "Bitter", 99.2, 4.7);
        Toxic t8 = new Toxic("Arsenic", "Metalloid", "Grey", 1.5, 9.8, "Russia", true, "Solid", 18, "ChemSafe", false, 7.0, "Jar", 400, "A", true, 15, "Garlic-like", 97.8, 4.3);
        Toxic t9 = new Toxic("Benzene", "Organic", "Colorless", 3.5, 9.1, "USA", true, "Liquid", 20, "PetroChem", true, 7.0, "Drum", 250, "A", true, 45, "Sweet", 96.5, 4.1);
        Toxic t10 = new Toxic("Formaldehyde", "Organic", "Colorless", 2.8, 8.9, "Japan", true, "Liquid", 22, "BioChem", true, 3.0, "Bottle", 270, "B+", true, 35, "Strong", 97.0, 4.2);

        t1.display();
        t2.display();
        t3.display();
        t4.display();
        t5.display();
        t6.display();
        t7.display();
        t8.display();
        t9.display();
        t10.display();
    }
}