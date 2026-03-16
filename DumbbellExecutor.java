class DumbbellExecutor {
    public static void main(String[] args) {

        Dumbbell d1 = new Dumbbell("PowerMax", 10, "Steel", 35, 8, "Black", false, 10, true, "Hex", 1500, 50, "Knurled", true, "India", 2, 4.5, true, "Box", 200);
        Dumbbell d2 = new Dumbbell("FitPro", 5, "Iron", 25, 6, "Silver", false, 5, true, "Round", 900, 80, "Rubber Grip", true, "China", 1, 4.2, true, "Box", 150);
        Dumbbell d3 = new Dumbbell("Titan", 15, "Steel", 40, 10, "Black", true, 20, true, "Adjustable", 3000, 30, "Knurled", true, "USA", 3, 4.6, true, "Box", 100);
        Dumbbell d4 = new Dumbbell("StrongLift", 20, "Iron", 45, 12, "Silver", true, 25, false, "Fixed", 3500, 20, "Rubber Grip", true, "Germany", 3, 4.7, true, "Box", 90);
        Dumbbell d5 = new Dumbbell("MaxFit", 12, "Steel", 38, 9, "Black", false, 12, true, "Hex", 1800, 40, "Knurled", true, "India", 2, 4.4, true, "Box", 120);
        Dumbbell d6 = new Dumbbell("GymPro", 8, "Iron", 30, 7, "Grey", false, 8, true, "Round", 1200, 60, "Rubber Grip", true, "China", 1, 4.1, true, "Box", 140);
        Dumbbell d7 = new Dumbbell("PowerLift", 25, "Steel", 50, 14, "Black", true, 30, false, "Adjustable", 4000, 15, "Knurled", true, "USA", 4, 4.8, true, "Box", 80);
        Dumbbell d8 = new Dumbbell("EliteGym", 18, "Iron", 42, 11, "Silver", true, 22, false, "Fixed", 3200, 25, "Rubber Grip", true, "Germany", 3, 4.5, true, "Box", 70);
        Dumbbell d9 = new Dumbbell("FlexPro", 7, "Steel", 28, 6, "Black", false, 7, true, "Hex", 1000, 90, "Knurled", true, "India", 1, 4.0, true, "Box", 180);
        Dumbbell d10 = new Dumbbell("IronKing", 30, "Steel", 55, 15, "Black", true, 35, false, "Adjustable", 5000, 10, "Knurled", true, "USA", 5, 4.9, true, "Box", 60);

        d1.display();
        d2.display();
        d3.display();
        d4.display();
        d5.display();
        d6.display();
        d7.display();
        d8.display();
        d9.display();
        d10.display();
    }
}