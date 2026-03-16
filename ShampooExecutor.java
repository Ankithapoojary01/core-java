class ShampooExecutor {
    public static void main(String[] args) {

        Shampoo s1 = new Shampoo("Dove", "Anti-Dandruff", 200, 250, "Floral", true, true, "All Hair", "White", 5.5, true, 100, "India", 36, "Bottle", 4.5, true, false, "Aloe Vera", "Daily");
        Shampoo s2 = new Shampoo("Pantene", "Volumizing", 180, 220, "Fruity", false, true, "Normal", "Transparent", 6.0, true, 80, "USA", 24, "Bottle", 4.3, true, false, "Pro-Vitamin B5", "3 times/week");
        Shampoo s3 = new Shampoo("Head & Shoulders", "Anti-Dandruff", 250, 300, "Mint", false, false, "Oily", "Blue", 5.8, false, 120, "UK", 36, "Bottle", 4.6, false, false, "Zinc Pyrithione", "Daily");
        Shampoo s4 = new Shampoo("Herbal Essences", "Herbal", 200, 280, "Lavender", true, true, "Dry", "Green", 5.6, true, 70, "USA", 24, "Bottle", 4.4, true, false, "Aloe Vera", "Daily");
        Shampoo s5 = new Shampoo("L'Oreal", "Color Protect", 220, 350, "Rose", false, true, "Colored", "Pink", 5.7, false, 90, "France", 36, "Bottle", 4.7, true, true, "Argan Oil", "2 times/week");
        Shampoo s6 = new Shampoo("Garnier", "Nourishing", 180, 200, "Coconut", true, false, "Dry", "White", 5.5, true, 60, "India", 24, "Bottle", 4.2, true, false, "Coconut Oil", "Daily");
        Shampoo s7 = new Shampoo("Tresemme", "Keratin Smooth", 200, 300, "Floral", false, false, "All Hair", "Transparent", 5.9, false, 75, "USA", 36, "Bottle", 4.5, true, true, "Keratin", "Daily");
        Shampoo s8 = new Shampoo("Clinic Plus", "Strengthening", 180, 180, "Neutral", true, true, "Normal", "White", 6.0, true, 110, "India", 24, "Bottle", 4.1, true, false, "Pro-Vitamin B5", "Daily");
        Shampoo s9 = new Shampoo("WOW", "Anti-Hairfall", 200, 320, "Herbal", true, true, "All Hair", "Green", 5.8, true, 50, "India", 36, "Bottle", 4.6, true, false, "Biotin", "Daily");
        Shampoo s10 = new Shampoo("Biotique", "Herbal", 250, 270, "Neem", true, true, "Oily", "Brown", 5.7, true, 40, "India", 24, "Bottle", 4.4, true, false, "Neem Extract", "Daily");

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();
        s6.display();
        s7.display();
        s8.display();
        s9.display();
        s10.display();
    }
}