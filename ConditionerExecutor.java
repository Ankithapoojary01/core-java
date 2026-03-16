class ConditionerExecutor {
    public static void main(String[] args) {

        Conditioner c1 = new Conditioner("Dove", "Moisturizing", 200, 250, "Floral", true, true, "Dry", "White", 5.5, true, 100, "India", 36, "Bottle", 4.5, true, true, "Aloe Vera", "Daily");
        Conditioner c2 = new Conditioner("Pantene", "Hair Fall Control", 180, 220, "Fruity", false, true, "Normal", "Transparent", 6.0, true, 80, "USA", 24, "Bottle", 4.3, true, true, "Pro-Vitamin B5", "3 times/week");
        Conditioner c3 = new Conditioner("L'Oreal", "Color Protect", 220, 350, "Rose", false, true, "Colored", "Pink", 5.7, false, 90, "France", 36, "Bottle", 4.7, true, true, "Argan Oil", "2 times/week");
        Conditioner c4 = new Conditioner("Garnier", "Nourishing", 180, 200, "Coconut", true, false, "Dry", "White", 5.5, true, 60, "India", 24, "Bottle", 4.2, true, true, "Coconut Oil", "Daily");
        Conditioner c5 = new Conditioner("Tresemme", "Keratin Smooth", 200, 300, "Floral", false, false, "All Hair", "Transparent", 5.9, false, 75, "USA", 36, "Bottle", 4.5, true, true, "Keratin", "Daily");
        Conditioner c6 = new Conditioner("WOW", "Anti-Hairfall", 200, 320, "Herbal", true, true, "All Hair", "Green", 5.8, true, 50, "India", 36, "Bottle", 4.6, true, true, "Biotin", "Daily");
        Conditioner c7 = new Conditioner("Biotique", "Herbal", 250, 270, "Neem", true, true, "Oily", "Brown", 5.7, true, 40, "India", 24, "Bottle", 4.4, true, true, "Neem Extract", "Daily");
        Conditioner c8 = new Conditioner("Herbal Essences", "Herbal", 200, 280, "Lavender", true, true, "Dry", "Green", 5.6, true, 70, "USA", 24, "Bottle", 4.4, true, true, "Aloe Vera", "Daily");
        Conditioner c9 = new Conditioner("Clinic Plus", "Strengthening", 180, 180, "Neutral", true, true, "Normal", "White", 6.0, true, 110, "India", 24, "Bottle", 4.1, true, true, "Pro-Vitamin B5", "Daily");
        Conditioner c10 = new Conditioner("Head & Shoulders", "Anti-Dandruff", 250, 300, "Mint", false, false, "Oily", "Blue", 5.8, false, 120, "UK", 36, "Bottle", 4.6, false, true, "Zinc Pyrithione", "Daily");

        c1.display();
        c2.display();
        c3.display();
        c4.display();
        c5.display();
        c6.display();
        c7.display();
        c8.display();
        c9.display();
        c10.display();
    }
}