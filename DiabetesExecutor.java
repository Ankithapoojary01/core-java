class DiabetesExecutor {
    public static void main(String[] args) {

        Diabetes d1 = new Diabetes("John Doe", 45, "Male", 78, 175, 110, 140, 6.5, "Type 2", true, "Metformin", 130, 85, 200, false, false, "Low Carb", "Walking", 3.5, 6);
        Diabetes d2 = new Diabetes("Jane Smith", 50, "Female", 68, 160, 120, 150, 7.0, "Type 2", true, "Insulin", 135, 88, 220, false, true, "Mediterranean", "Yoga", 4.0, 3);
        Diabetes d3 = new Diabetes("Robert Brown", 35, "Male", 85, 180, 100, 130, 5.8, "Type 1", true, "Insulin", 120, 80, 190, true, false, "Low Carb", "Gym", 3.2, 12);
        Diabetes d4 = new Diabetes("Emily White", 60, "Female", 70, 165, 115, 145, 6.8, "Type 2", false, "Metformin", 140, 90, 210, false, false, "Low Fat", "Walking", 3.8, 6);
        Diabetes d5 = new Diabetes("Michael Green", 40, "Male", 90, 178, 130, 160, 7.2, "Type 2", true, "Insulin", 145, 95, 230, true, true, "Low Carb", "Gym", 4.5, 3);
        Diabetes d6 = new Diabetes("Sarah Johnson", 55, "Female", 65, 162, 110, 140, 6.3, "Type 2", false, "Metformin", 130, 85, 200, false, false, "Mediterranean", "Yoga", 3.6, 6);
        Diabetes d7 = new Diabetes("William Lee", 38, "Male", 82, 176, 105, 135, 5.9, "Type 1", true, "Insulin", 125, 82, 195, true, false, "Low Carb", "Gym", 3.3, 12);
        Diabetes d8 = new Diabetes("Olivia Davis", 48, "Female", 72, 168, 118, 148, 6.9, "Type 2", false, "Metformin", 138, 88, 215, false, true, "Low Fat", "Walking", 3.9, 6);
        Diabetes d9 = new Diabetes("James Wilson", 42, "Male", 88, 182, 125, 155, 7.1, "Type 2", true, "Insulin", 142, 92, 225, true, true, "Low Carb", "Gym", 4.2, 3);
        Diabetes d10 = new Diabetes("Sophia Martinez", 36, "Female", 68, 160, 108, 138, 6.0, "Type 1", true, "Insulin", 128, 83, 198, false, false, "Mediterranean", "Yoga", 3.4, 12);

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