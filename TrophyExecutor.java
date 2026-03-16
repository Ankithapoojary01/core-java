class TrophyExecutor {
    public static void main(String[] args) {

        Trophy t1 = new Trophy("Champion Cup", "Metal", 30.0, 2.5, "Gold", "Cup", true, 5000, "TrophyKing", 50, true, "India", 10.0, "Polished", 10, "Sports", true, 4.5, 200, "Box");
        Trophy t2 = new Trophy("Best Player Medal", "Alloy", 10.0, 0.2, "Silver", "Medal", true, 800, "MedalWorks", 100, true, "USA", 5.0, "Matte", 5, "Sports", true, 4.3, 500, "Pouch");
        Trophy t3 = new Trophy("Employee of the Month", "Crystal", 25.0, 1.5, "Transparent", "Plaque", true, 3500, "CrystalArt", 30, true, "Germany", 8.0, "Glossy", 8, "Corporate", true, 4.6, 120, "Box");
        Trophy t4 = new Trophy("Top Scorer Trophy", "Metal", 28.0, 2.0, "Bronze", "Cup", true, 4200, "TrophyKing", 40, true, "India", 9.0, "Polished", 9, "Sports", true, 4.4, 180, "Box");
        Trophy t5 = new Trophy("Leadership Award", "Wood", 35.0, 3.0, "Brown", "Plaque", true, 3000, "WoodArt", 25, true, "Canada", 12.0, "Matte", 10, "Corporate", true, 4.2, 100, "Box");
        Trophy t6 = new Trophy("Science Fair Trophy", "Metal", 32.0, 2.8, "Silver", "Cup", false, 4800, "TrophyWorks", 35, true, "USA", 11.0, "Polished", 10, "Education", true, 4.5, 140, "Box");
        Trophy t7 = new Trophy("Art Competition Trophy", "Acrylic", 20.0, 1.0, "Transparent", "Cup", true, 2500, "AcrylicArt", 45, true, "UK", 7.0, "Glossy", 7, "Arts", true, 4.3, 90, "Box");
        Trophy t8 = new Trophy("Marathon Winner Trophy", "Metal", 40.0, 3.5, "Gold", "Cup", true, 6000, "SportsTrophies", 20, true, "India", 13.0, "Polished", 12, "Sports", true, 4.7, 60, "Box");
        Trophy t9 = new Trophy("Chess Champion Trophy", "Wood", 27.0, 2.0, "Brown", "Cup", true, 3200, "TrophyKing", 30, true, "India", 9.0, "Matte", 8, "Sports", true, 4.4, 110, "Box");
        Trophy t10 = new Trophy("Debate Winner Trophy", "Crystal", 22.0, 1.8, "Transparent", "Plaque", true, 3700, "CrystalArt", 25, true, "Germany", 8.0, "Glossy", 9, "Education", true, 4.5, 80, "Box");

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