class BodyLotionExecutor {
    public static void main(String[] args) {

        BodyLotion lotionOne = new BodyLotion("Nivea", "Moisturizing", "Aloe", 200, 250, true, 24, 5, 1000, "Dry", false, 500, 300, "White", "India", 10, true, 50, "01-01-2024", "01-01-2026");
        BodyLotion lotionTwo = new BodyLotion("Vaseline", "Hydrating", "Cocoa", 300, 300, false, 36, 4, 800, "Normal", false, 600, 350, "Cream", "India", 5, true, 40, "02-02-2024", "02-02-2027");
        BodyLotion lotionThree = new BodyLotion("Himalaya", "Herbal", "Neem", 150, 200, true, 24, 5, 900, "Oily", true, 400, 250, "Green", "India", 15, true, 30, "03-03-2024", "03-03-2026");
        BodyLotion lotionFour = new BodyLotion("Dove", "Softening", "Milk", 250, 280, false, 30, 4, 700, "Sensitive", false, 450, 270, "White", "USA", 8, true, 35, "04-04-2024", "04-04-2027");
        BodyLotion lotionFive = new BodyLotion("Ponds", "Light", "Rose", 180, 220, false, 24, 4, 600, "Combination", false, 300, 200, "Pink", "India", 12, false, 25, "05-05-2024", "05-05-2026");

        BodyLotion lotionSix = new BodyLotion("Nivea", "Cooling", "Mint", 220, 260, true, 24, 5, 950, "Dry", false, 520, 310, "White", "India", 10, true, 55, "06-06-2024", "06-06-2026");
        BodyLotion lotionSeven = new BodyLotion("Vaseline", "Repair", "Honey", 320, 310, false, 36, 4, 820, "Normal", false, 610, 360, "Cream", "India", 6, true, 42, "07-07-2024", "07-07-2027");
        BodyLotion lotionEight = new BodyLotion("Himalaya", "Ayurvedic", "Tulsi", 170, 210, true, 24, 5, 910, "Oily", true, 410, 255, "Green", "India", 15, true, 32, "08-08-2024", "08-08-2026");
        BodyLotion lotionNine = new BodyLotion("Dove", "Nourishing", "Shea", 260, 290, false, 30, 4, 720, "Sensitive", false, 460, 275, "White", "USA", 9, true, 36, "09-09-2024", "09-09-2027");
        BodyLotion lotionTen = new BodyLotion("Ponds", "Glow", "Jasmine", 190, 230, false, 24, 4, 610, "Combination", false, 310, 205, "Pink", "India", 12, false, 28, "10-10-2024", "10-10-2026");

        BodyLotion lotionEleven = new BodyLotion("Nivea", "DeepCare", "Berry", 210, 255, true, 24, 5, 980, "Dry", false, 530, 320, "White", "India", 11, true, 58, "11-11-2024", "11-11-2026");
        BodyLotion lotionTwelve = new BodyLotion("Vaseline", "Intensive", "Almond", 330, 320, false, 36, 4, 830, "Normal", false, 620, 370, "Cream", "India", 7, true, 45, "12-12-2024", "12-12-2027");
        BodyLotion lotionThirteen = new BodyLotion("Himalaya", "Natural", "Sandal", 160, 205, true, 24, 5, 920, "Oily", true, 420, 260, "Green", "India", 14, true, 34, "13-01-2025", "13-01-2027");
        BodyLotion lotionFourteen = new BodyLotion("Dove", "Silky", "Vanilla", 270, 300, false, 30, 4, 740, "Sensitive", false, 470, 280, "White", "USA", 10, true, 38, "14-02-2025", "14-02-2028");
        BodyLotion lotionFifteen = new BodyLotion("Ponds", "Fresh", "Lily", 200, 240, false, 24, 4, 620, "Combination", false, 320, 210, "Pink", "India", 13, false, 30, "15-03-2025", "15-03-2027");

        BodyLotion lotionSixteen = new BodyLotion("Nivea", "Hydra", "Ocean", 230, 270, true, 24, 5, 990, "Dry", false, 540, 330, "White", "India", 10, true, 60, "16-04-2025", "16-04-2027");
        BodyLotion lotionSeventeen = new BodyLotion("Vaseline", "Smooth", "Lavender", 340, 330, false, 36, 4, 840, "Normal", false, 630, 380, "Cream", "India", 6, true, 47, "17-05-2025", "17-05-2028");
        BodyLotion lotionEighteen = new BodyLotion("Himalaya", "Pure", "Amla", 180, 215, true, 24, 5, 930, "Oily", true, 430, 270, "Green", "India", 15, true, 36, "18-06-2025", "18-06-2027");
        BodyLotion lotionNineteen = new BodyLotion("Dove", "Care", "Coconut", 280, 310, false, 30, 4, 750, "Sensitive", false, 480, 290, "White", "USA", 9, true, 40, "19-07-2025", "19-07-2028");
        BodyLotion lotionTwenty = new BodyLotion("Ponds", "Soft", "Rose", 210, 250, false, 24, 4, 630, "Combination", false, 330, 220, "Pink", "India", 12, false, 32, "20-08-2025", "20-08-2027");

        BodyLotion lotionTwentyOne = new BodyLotion("Nivea", "Ultra", "Citrus", 240, 280, true, 24, 5, 1000, "Dry", false, 550, 340, "White", "India", 11, true, 62, "21-09-2025", "21-09-2027");
        BodyLotion lotionTwentyTwo = new BodyLotion("Vaseline", "Advanced", "Rose", 350, 340, false, 36, 4, 850, "Normal", false, 640, 390, "Cream", "India", 7, true, 50, "22-10-2025", "22-10-2028");
        BodyLotion lotionTwentyThree = new BodyLotion("Himalaya", "HerbCare", "Neem", 190, 220, true, 24, 5, 940, "Oily", true, 440, 280, "Green", "India", 15, true, 38, "23-11-2025", "23-11-2027");
        BodyLotion lotionTwentyFour = new BodyLotion("Dove", "Glow", "Peach", 290, 320, false, 30, 4, 760, "Sensitive", false, 490, 300, "White", "USA", 10, true, 42, "24-12-2025", "24-12-2028");
        BodyLotion lotionTwentyFive = new BodyLotion("Ponds", "Radiant", "Lotus", 220, 260, false, 24, 4, 650, "Combination", false, 340, 230, "Pink", "India", 13, false, 35, "25-01-2026", "25-01-2028");
    }
}