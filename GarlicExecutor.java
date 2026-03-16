class GarlicExecutor {
    public static void main(String[] args) {

        Garlic g1 = new Garlic("White Garlic", "White", 1.0, 120, "India", 12, true, "Whole", 100, "FarmFresh", false, 65.0, "Net Bag", 30, "A", true, 200, "Strong", 98.5, 4.5);
        Garlic g2 = new Garlic("Red Garlic", "Red", 0.8, 140, "China", 10, false, "Whole", 80, "AgroBest", false, 60.0, "Sack", 25, "B", true, 150, "Medium", 97.0, 4.2);
        Garlic g3 = new Garlic("Elephant Garlic", "Off White", 1.5, 200, "USA", 6, true, "Whole", 60, "PremiumFarm", false, 70.0, "Box", 40, "A+", true, 90, "Mild", 99.0, 4.7);
        Garlic g4 = new Garlic("Organic Garlic", "White", 1.2, 180, "India", 11, true, "Peeled", 90, "GreenFarm", true, 55.0, "Packet", 20, "A", true, 170, "Fresh", 98.8, 4.6);
        Garlic g5 = new Garlic("Black Garlic", "Black", 0.5, 300, "Korea", 8, true, "Processed", 40, "HealthPlus", true, 50.0, "Jar", 60, "Premium", true, 60, "Sweet", 99.5, 4.9);
        Garlic g6 = new Garlic("Desi Garlic", "White", 1.0, 110, "India", 13, false, "Whole", 150, "LocalFarm", false, 68.0, "Bag", 28, "B", false, 250, "Strong", 96.5, 4.0);
        Garlic g7 = new Garlic("Hybrid Garlic", "Cream", 1.3, 160, "Spain", 9, false, "Whole", 70, "EuroFarm", false, 62.0, "Box", 35, "A", true, 120, "Balanced", 97.8, 4.3);
        Garlic g8 = new Garlic("Small Garlic", "White", 0.6, 100, "India", 14, false, "Whole", 200, "BudgetFarm", false, 66.0, "Net Bag", 22, "C", false, 300, "Sharp", 95.5, 3.8);
        Garlic g9 = new Garlic("Large Garlic", "White", 1.8, 210, "Egypt", 7, true, "Whole", 50, "ExportAgro", false, 64.0, "Crate", 45, "A+", true, 80, "Rich", 99.2, 4.8);
        Garlic g10 = new Garlic("Processed Garlic", "Yellow", 0.7, 170, "Thailand", 10, false, "Paste", 120, "KitchenPro", true, 58.0, "Tube", 50, "B+", false, 190, "Strong", 96.8, 4.1);

        g1.display();
        g2.display();
        g3.display();
        g4.display();
        g5.display();
        g6.display();
        g7.display();
        g8.display();
        g9.display();
        g10.display();
    }
}