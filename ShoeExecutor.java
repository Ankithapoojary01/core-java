class ShoeExecutor {
    public static void main(String[] args) {

        Shoe shoeOne = new Shoe("Nike", "Running", "Black", 9, 5000, true, "Mesh", 300, "Men", 100, 60, 5, 1200, 10, true, "Rubber", 12, "USA", "01-01-2024", "01-01-2028");
        Shoe shoeTwo = new Shoe("Adidas", "Sports", "White", 8, 4500, true, "Synthetic", 280, "Women", 120, 70, 4, 900, 8, true, "Foam", 10, "Germany", "02-02-2024", "02-02-2028");
        Shoe shoeThree = new Shoe("Puma", "Casual", "Blue", 7, 3000, false, "Canvas", 260, "Men", 90, 50, 4, 800, 12, false, "Rubber", 8, "Germany", "03-03-2024", "03-03-2027");
        Shoe shoeFour = new Shoe("Reebok", "Gym", "Grey", 10, 4000, true, "Mesh", 310, "Men", 80, 45, 5, 700, 15, true, "Rubber", 12, "USA", "04-04-2024", "04-04-2028");
        Shoe shoeFive = new Shoe("Fila", "Casual", "Red", 6, 2500, false, "Synthetic", 250, "Women", 110, 65, 4, 600, 10, false, "Foam", 6, "Italy", "05-05-2024", "05-05-2027");

        Shoe shoeSix = new Shoe("Sparx", "Running", "Black", 9, 2000, true, "Mesh", 290, "Men", 130, 80, 4, 500, 10, true, "Rubber", 6, "India", "06-06-2024", "06-06-2027");
        Shoe shoeSeven = new Shoe("Bata", "Formal", "Brown", 8, 2200, false, "Leather", 320, "Men", 100, 55, 4, 400, 5, false, "Leather", 12, "India", "07-07-2024", "07-07-2029");
        Shoe shoeEight = new Shoe("Woodland", "Boot", "Tan", 10, 6000, true, "Leather", 500, "Men", 70, 30, 5, 900, 20, true, "Rubber", 18, "India", "08-08-2024", "08-08-2030");
        Shoe shoeNine = new Shoe("Crocs", "SlipOn", "Green", 7, 3500, false, "Foam", 200, "Unisex", 140, 90, 4, 1100, 12, true, "Foam", 6, "USA", "09-09-2024", "09-09-2027");
        Shoe shoeTen = new Shoe("Campus", "Sports", "Blue", 9, 1800, true, "Mesh", 270, "Men", 150, 95, 4, 450, 10, false, "Rubber", 6, "India", "10-10-2024", "10-10-2027");

        Shoe shoeEleven = new Shoe("RedTape", "Casual", "Black", 8, 3200, false, "Leather", 300, "Men", 85, 40, 4, 600, 15, false, "Rubber", 12, "India", "11-11-2024", "11-11-2029");
        Shoe shoeTwelve = new Shoe("Liberty", "Formal", "Brown", 9, 2800, false, "Leather", 310, "Men", 95, 50, 4, 500, 10, false, "Leather", 12, "India", "12-12-2024", "12-12-2029");
        Shoe shoeThirteen = new Shoe("HushPuppies", "Formal", "Black", 8, 5000, false, "Leather", 330, "Men", 60, 25, 5, 800, 18, false, "Leather", 18, "USA", "13-01-2025", "13-01-2030");
        Shoe shoeFourteen = new Shoe("Clarks", "Formal", "Tan", 9, 5500, false, "Leather", 340, "Men", 55, 20, 5, 900, 20, false, "Leather", 18, "UK", "14-02-2025", "14-02-2030");
        Shoe shoeFifteen = new Shoe("Skechers", "Walking", "Grey", 10, 4800, true, "Mesh", 290, "Women", 75, 35, 5, 1000, 15, true, "Foam", 12, "USA", "15-03-2025", "15-03-2029");

        Shoe shoeSixteen = new Shoe("Asics", "Running", "Blue", 9, 7000, true, "Mesh", 280, "Men", 65, 30, 5, 1200, 18, true, "Gel", 12, "Japan", "16-04-2025", "16-04-2029");
        Shoe shoeSeventeen = new Shoe("NewBalance", "Sports", "Grey", 8, 6500, true, "Mesh", 300, "Women", 70, 32, 5, 1100, 15, true, "Foam", 12, "USA", "17-05-2025", "17-05-2029");
        Shoe shoeEighteen = new Shoe("Converse", "Casual", "White", 7, 4000, false, "Canvas", 260, "Unisex", 120, 75, 4, 950, 10, false, "Rubber", 8, "USA", "18-06-2025", "18-06-2028");
        Shoe shoeNineteen = new Shoe("Vans", "Skate", "Black", 9, 4200, true, "Canvas", 270, "Unisex", 110, 65, 4, 900, 12, false, "Rubber", 8, "USA", "19-07-2025", "19-07-2028");
        Shoe shoeTwenty = new Shoe("LeeCooper", "Casual", "Brown", 8, 3000, false, "Leather", 290, "Men", 100, 55, 4, 700, 10, false, "Rubber", 10, "UK", "20-08-2025", "20-08-2028");

        Shoe shoeTwentyOne = new Shoe("Gucci", "Luxury", "Black", 9, 20000, false, "Leather", 350, "Men", 30, 10, 5, 1500, 25, false, "Leather", 24, "Italy", "21-09-2025", "21-09-2032");
        Shoe shoeTwentyTwo = new Shoe("LouisVuitton", "Luxury", "Brown", 8, 25000, false, "Leather", 360, "Women", 25, 8, 5, 1600, 25, false, "Leather", 24, "France", "22-10-2025", "22-10-2032");
        Shoe shoeTwentyThree = new Shoe("Zara", "Casual", "White", 7, 3500, false, "Synthetic", 250, "Women", 130, 85, 4, 800, 10, false, "Rubber", 8, "Spain", "23-11-2025", "23-11-2028");
        Shoe shoeTwentyFour = new Shoe("H&M", "Casual", "Black", 6, 2800, false, "Synthetic", 240, "Women", 140, 90, 3, 700, 8, false, "Rubber", 6, "Sweden", "24-12-2025", "24-12-2028");
        Shoe shoeTwentyFive = new Shoe("Decathlon", "Sports", "Blue", 9, 2200, true, "Mesh", 270, "Men", 150, 95, 4, 600, 12, true, "Rubber", 10, "France", "25-01-2026", "25-01-2029");
    }
}