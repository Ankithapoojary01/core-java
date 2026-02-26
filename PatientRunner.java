public class PatientRunner {
    public static void main(String[] args) {
        Patient patient = new Patient("Ravi", "Fever");
        patient.sick();
        Mobile mobile = new Mobile();
        mobile.register("Ravi", "Fever", "ravi@gmail.com", 9876543210L);
    }
}