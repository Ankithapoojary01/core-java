class LotionExecutor {
    public static void main(String[] args) {

        Lotion l1 = new Lotion("Nivea", "Moisturizing", 200, 350, "Almond", true, true, true, "Dry", "White", 5.5, 100, "Germany", 36, "Bottle", 4.5, true, false, "Almond Oil", "Daily");
        Lotion l2 = new Lotion("Himalaya", "Sunscreen", 150, 250, "Herbal", true, true, true, "All", "White", 6.0, 80, "India", 24, "Tube", 4.3, true, false, "Aloe Vera", "Daily");
        Lotion l3 = new Lotion("Lotus Herbals", "Anti-Aging", 120, 450, "Rose", true, true, true, "All", "White", 5.8, 60, "India", 36, "Jar", 4.6, true, false, "Shea Butter", "Daily");
        Lotion l4 = new Lotion("Vaseline", "Moisturizing", 250, 300, "Neutral", true, true, true, "Dry", "White", 5.5, 120, "USA", 24, "Jar", 4.4, true, false, "Glycerin", "Daily");
        Lotion l5 = new Lotion("Biotique", "Herbal", 200, 320, "Neem", true, true, true, "All", "Green", 5.7, 50, "India", 36, "Bottle", 4.6, true, false, "Neem Extract", "Daily");
        Lotion l6 = new Lotion("Cetaphil", "Sensitive", 180, 400, "Neutral", true, true, true, "Sensitive", "White", 5.5, 70, "USA", 36, "Pump Bottle", 4.7, true, true, "Chamomile", "Daily");
        Lotion l7 = new Lotion("Aveeno", "Moisturizing", 220, 380, "Oatmeal", true, true, true, "Dry", "White", 5.6, 90, "USA", 24, "Bottle", 4.5, true, false, "Oat Extract", "Daily");
        Lotion l8 = new Lotion("Neutrogena", "Sunscreen", 150, 350, "Neutral", true, true, true, "All", "White", 6.0, 60, "USA", 36, "Tube", 4.4, true, false, "Titanium Dioxide", "Daily");
        Lotion l9 = new Lotion("Pond's", "Moisturizing", 200, 280, "Rose", true, true, true, "All", "White", 5.5, 110, "India", 24, "Bottle", 4.2, true, false, "Vitamin E", "Daily");
        Lotion l10 = new Lotion("The Body Shop", "Anti-Aging", 120, 450, "Shea", true, true, true, "All", "White", 5.8, 40, "UK", 36, "Jar", 4.6, true, false, "Shea Butter", "Daily");

        l1.display();
        l2.display();
        l3.display();
        l4.display();
        l5.display();
        l6.display();
        l7.display();
        l8.display();
        l9.display();
        l10.display();
    }
}