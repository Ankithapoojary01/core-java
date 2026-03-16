class WalletExecutor {
    public static void main(String[] args) {

        Wallet walletOne = new Wallet("Wildcraft", "Leather", "Black", 1200, 3, true, 8, true, 200, "BiFold", "India", 100, 50, 5, 1000, 10, true, 12, "01-01-2024", "01-01-2030");
        Wallet walletTwo = new Wallet("Puma", "Synthetic", "Brown", 900, 2, false, 6, false, 180, "Slim", "Germany", 120, 60, 4, 800, 5, false, 10, "02-02-2024", "02-02-2029");
        Wallet walletThree = new Wallet("Nike", "Leather", "Blue", 1500, 4, true, 10, true, 220, "TriFold", "USA", 90, 40, 5, 1200, 15, true, 18, "03-03-2024", "03-03-2031");
        Wallet walletFour = new Wallet("Adidas", "Canvas", "Grey", 700, 2, false, 5, false, 170, "Compact", "Germany", 110, 55, 4, 700, 8, false, 9, "04-04-2024", "04-04-2028");
        Wallet walletFive = new Wallet("Woodland", "Leather", "Tan", 1800, 5, true, 12, true, 250, "Travel", "India", 80, 35, 5, 1500, 20, true, 24, "05-05-2024", "05-05-2032");

        Wallet walletSix = new Wallet("Fastrack", "Synthetic", "Black", 800, 3, true, 7, false, 190, "BiFold", "India", 130, 70, 4, 600, 10, false, 12, "06-06-2024", "06-06-2029");
        Wallet walletSeven = new Wallet("Levis", "Leather", "Brown", 1400, 4, true, 9, true, 210, "TriFold", "USA", 95, 45, 5, 1100, 12, true, 18, "07-07-2024", "07-07-2031");
        Wallet walletEight = new Wallet("Tommy", "Leather", "Blue", 2000, 5, true, 11, true, 240, "Travel", "USA", 70, 30, 5, 1400, 18, true, 24, "08-08-2024", "08-08-2032");
        Wallet walletNine = new Wallet("Gucci", "Leather", "Black", 5000, 6, true, 15, true, 300, "Luxury", "Italy", 50, 20, 5, 2000, 25, true, 36, "09-09-2024", "09-09-2035");
        Wallet walletTen = new Wallet("Zara", "Synthetic", "Grey", 1000, 3, false, 6, false, 180, "Slim", "Spain", 120, 65, 4, 750, 10, false, 12, "10-10-2024", "10-10-2029");

        Wallet walletEleven = new Wallet("H&M", "Canvas", "Green", 600, 2, false, 4, false, 160, "Compact", "Sweden", 140, 80, 3, 500, 5, false, 6, "11-11-2024", "11-11-2028");
        Wallet walletTwelve = new Wallet("AllenSolly", "Leather", "Brown", 1600, 4, true, 9, true, 220, "BiFold", "India", 85, 40, 5, 1000, 15, true, 18, "12-12-2024", "12-12-2031");
        Wallet walletThirteen = new Wallet("PeterEngland", "Synthetic", "Black", 900, 3, false, 6, false, 180, "Slim", "India", 110, 60, 4, 700, 8, false, 12, "13-01-2025", "13-01-2029");
        Wallet walletFourteen = new Wallet("VanHeusen", "Leather", "Tan", 1700, 5, true, 10, true, 230, "Travel", "India", 75, 35, 5, 1300, 18, true, 24, "14-02-2025", "14-02-2032");
        Wallet walletFifteen = new Wallet("LouisPhilippe", "Leather", "Black", 2200, 5, true, 12, true, 260, "Luxury", "India", 65, 25, 5, 1500, 20, true, 24, "15-03-2025", "15-03-2033");

        Wallet walletSixteen = new Wallet("Skybags", "Synthetic", "Blue", 750, 3, false, 7, false, 170, "BiFold", "India", 130, 70, 4, 650, 10, false, 12, "16-04-2025", "16-04-2029");
        Wallet walletSeventeen = new Wallet("AmericanTourister", "Canvas", "Grey", 850, 3, false, 6, false, 180, "Compact", "USA", 120, 60, 4, 700, 12, false, 12, "17-05-2025", "17-05-2030");
        Wallet walletEighteen = new Wallet("Safari", "Leather", "Brown", 1300, 4, true, 9, true, 210, "TriFold", "India", 90, 45, 5, 900, 15, true, 18, "18-06-2025", "18-06-2031");
        Wallet walletNineteen = new Wallet("Reebok", "Synthetic", "Black", 950, 3, false, 6, false, 175, "Slim", "USA", 115, 55, 4, 600, 10, false, 12, "19-07-2025", "19-07-2029");
        Wallet walletTwenty = new Wallet("Fila", "Canvas", "White", 700, 2, false, 5, false, 160, "Compact", "Italy", 140, 75, 3, 500, 5, false, 8, "20-08-2025", "20-08-2028");

        Wallet walletTwentyOne = new Wallet("Diesel", "Leather", "Black", 2500, 6, true, 14, true, 280, "Luxury", "Italy", 55, 20, 5, 1800, 22, true, 30, "21-09-2025", "21-09-2034");
        Wallet walletTwentyTwo = new Wallet("CalvinKlein", "Leather", "Grey", 2700, 5, true, 12, true, 260, "Luxury", "USA", 60, 25, 5, 1700, 20, true, 30, "22-10-2025", "22-10-2034");
        Wallet walletTwentyThree = new Wallet("Baggit", "Synthetic", "Pink", 800, 3, true, 7, false, 180, "BiFold", "India", 125, 65, 4, 700, 12, false, 12, "23-11-2025", "23-11-2029");
        Wallet walletTwentyFour = new Wallet("Caprese", "Leather", "Red", 1900, 4, true, 10, true, 240, "Travel", "India", 70, 30, 5, 1200, 18, true, 24, "24-12-2025", "24-12-2032");
        Wallet walletTwentyFive = new Wallet("Lavie", "Synthetic", "Purple", 950, 3, false, 6, false, 185, "Slim", "India", 110, 55, 4, 650, 10, false, 12, "25-01-2026", "25-01-2030");
    }
}