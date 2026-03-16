class EducationRunner {
    public static void main(String[] args) {

        Education e1 = new Education("Java Bootcamp", "Course", "Java Programming", "New York", "USA", 5, 50, true, true, 500, "Students", 2023, "9AM-5PM", "English", true, true, true, "contact@bootcamp.com", "www.bootcamp.com", "Intensive Java course");
        Education e2 = new Education("Data Science Seminar", "Seminar", "Data Science", "London", "UK", 2, 100, true, true, 300, "Professionals", 2022, "10AM-4PM", "English", true, false, true, "info@dataseminar.co.uk", "www.dataseminar.co.uk", "Seminar on Data Science trends");
        Education e3 = new Education("AI Workshop", "Workshop", "Artificial Intelligence", "Berlin", "Germany", 3, 40, true, true, 400, "Students", 2023, "9AM-3PM", "English", true, true, true, "contact@innovateai.de", "www.innovateai.de", "Workshop on AI applications");
        Education e4 = new Education("Web Dev Bootcamp", "Course", "Web Development", "Tokyo", "Japan", 7, 60, true, true, 600, "Students", 2024, "9AM-5PM", "Japanese", true, true, true, "hello@codemaster.jp", "www.codemaster.jp", "Complete web development bootcamp");
        Education e5 = new Education("Leadership Training", "Training", "Leadership Skills", "Sydney", "Australia", 3, 30, false, true, 700, "Professionals", 2023, "9AM-5PM", "English", true, true, true, "contact@leadplus.au", "www.leadplus.au", "Training to improve leadership skills");
        Education e6 = new Education("Machine Learning Seminar", "Seminar", "ML", "Toronto", "Canada", 2, 80, true, true, 350, "Students", 2022, "10AM-4PM", "English", true, false, true, "info@techevents.ca", "www.techevents.ca", "Seminar on ML techniques");
        Education e7 = new Education("Cybersecurity Workshop", "Workshop", "Cybersecurity", "Singapore", "Singapore", 3, 45, true, true, 450, "Professionals", 2023, "9AM-3PM", "English", true, true, true, "contact@securenet.sg", "www.securenet.sg", "Hands-on cybersecurity workshop");
        Education e8 = new Education("Cloud Computing Bootcamp", "Course", "Cloud Computing", "Bangalore", "India", 5, 50, true, true, 500, "Students", 2023, "9AM-5PM", "English", true, true, true, "info@cloudacademy.in", "www.cloudacademy.in", "Cloud computing full course");
        Education e9 = new Education("Soft Skills Training", "Training", "Soft Skills", "Paris", "France", 2, 35, false, true, 300, "Professionals", 2023, "9AM-4PM", "French", true, true, true, "contact@skillup.fr", "www.skillup.fr", "Training to enhance soft skills");
        Education e10 = new Education("Blockchain Workshop", "Workshop", "Blockchain", "Dubai", "UAE", 3, 40, true, true, 400, "Students", 2023, "9AM-3PM", "English", true, true, true, "info@blocktech.ae", "www.blocktech.ae", "Workshop on blockchain technology");

        e1.display();
        e2.display();
        e3.display();
        e4.display();
        e5.display();
        e6.display();
        e7.display();
        e8.display();
        e9.display();
        e10.display();
    }
}