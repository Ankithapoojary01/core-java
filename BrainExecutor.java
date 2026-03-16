class BrainExecutor {
    public static void main(String[] args) {

        Brain b1 = new Brain("Alice", 25, "Female", 1.4, "Right", 120, true, false, 86000, 42000, 50, 750, "Long-term", 8.5, true, true, "Frontal", 9.0, true, "USA");
        Brain b2 = new Brain("Bob", 30, "Male", 1.5, "Right", 110, true, false, 90000, 43000, 48, 720, "Short-term", 7.5, true, false, "Occipital", 8.0, false, "UK");
        Brain b3 = new Brain("Charlie", 22, "Male", 1.3, "Left", 130, false, true, 87000, 41000, 52, 760, "Long-term", 9.0, true, true, "Parietal", 9.5, true, "Canada");
        Brain b4 = new Brain("Diana", 28, "Female", 1.4, "Right", 125, true, false, 88000, 42000, 49, 740, "Short-term", 8.0, true, false, "Frontal", 8.5, true, "Germany");
        Brain b5 = new Brain("Ethan", 35, "Male", 1.6, "Right", 115, true, false, 89000, 43000, 51, 730, "Long-term", 7.8, true, true, "Temporal", 8.0, false, "India");
        Brain b6 = new Brain("Fiona", 26, "Female", 1.3, "Left", 135, false, true, 86000, 41000, 50, 750, "Long-term", 9.2, true, true, "Occipital", 9.2, true, "France");
        Brain b7 = new Brain("George", 40, "Male", 1.5, "Right", 105, true, false, 90000, 43000, 47, 710, "Short-term", 7.0, false, true, "Frontal", 7.5, false, "USA");
        Brain b8 = new Brain("Hannah", 32, "Female", 1.4, "Right", 128, true, false, 87000, 42000, 49, 740, "Long-term", 8.8, true, true, "Parietal", 8.8, true, "UK");
        Brain b9 = new Brain("Ian", 29, "Male", 1.5, "Left", 118, false, true, 88000, 43000, 50, 720, "Long-term", 8.0, true, false, "Temporal", 8.3, false, "Australia");
        Brain b10 = new Brain("Julia", 24, "Female", 1.3, "Right", 132, true, false, 86000, 41000, 51, 750, "Long-term", 9.1, true, true, "Frontal", 9.0, true, "Canada");

        b1.display();
        b2.display();
        b3.display();
        b4.display();
        b5.display();
        b6.display();
        b7.display();
        b8.display();
        b9.display();
        b10.display();
    }
}