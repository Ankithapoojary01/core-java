class MapDataExecutor {
    public static void main(String[] args) {

        MapData m1 = new MapData("World Map", "Political", "Global", 1.0, 100, 70, "Mercator", true, 500, "GeoPub", 2022, true, 0.2, "English", 5, "USA", true, 50, "Paper", 4.5);
        MapData m2 = new MapData("India Map", "Physical", "India", 1.5, 80, 60, "Lambert", true, 300, "Survey India", 2021, true, 0.15, "English", 6, "India", true, 100, "Paper", 4.6);
        MapData m3 = new MapData("Asia Map", "Political", "Asia", 1.2, 90, 65, "Mercator", true, 450, "MapWorld", 2020, false, 0.18, "English", 5, "UK", false, 40, "Poster", 4.3);
        MapData m4 = new MapData("Europe Map", "Physical", "Europe", 1.3, 85, 60, "Robinson", true, 400, "EuroMaps", 2019, true, 0.2, "French", 6, "France", true, 35, "Paper", 4.2);
        MapData m5 = new MapData("Africa Map", "Political", "Africa", 1.4, 88, 62, "Mercator", true, 420, "GeoAfrica", 2021, false, 0.17, "English", 5, "South Africa", false, 45, "Poster", 4.1);
        MapData m6 = new MapData("USA Map", "Road", "USA", 1.1, 95, 70, "Albers", true, 550, "USMaps", 2023, true, 0.25, "English", 7, "USA", true, 60, "Laminated", 4.7);
        MapData m7 = new MapData("City Map", "Urban", "New York", 2.0, 60, 50, "Grid", true, 200, "CityMaps", 2022, false, 0.1, "English", 8, "USA", true, 120, "Paper", 4.4);
        MapData m8 = new MapData("Tourist Map", "Guide", "Paris", 2.5, 55, 45, "Grid", true, 250, "TravelMaps", 2023, true, 0.12, "French", 7, "France", true, 80, "Folded", 4.6);
        MapData m9 = new MapData("Ocean Map", "Thematic", "Pacific", 1.8, 110, 75, "Mercator", true, 600, "Oceanic", 2020, true, 0.3, "English", 6, "Australia", false, 25, "Poster", 4.3);
        MapData m10 = new MapData("Antarctica Map", "Scientific", "Antarctica", 2.2, 120, 80, "Polar", false, 700, "ScienceMaps", 2018, true, 0.35, "English", 9, "Norway", true, 15, "Laminated", 4.8);

        m1.display();
        m2.display();
        m3.display();
        m4.display();
        m5.display();
        m6.display();
        m7.display();
        m8.display();
        m9.display();
        m10.display();
    }
}