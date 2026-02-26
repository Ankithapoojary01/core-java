class Mobile {
    Reception reception = new Reception();
    void register(String patientName, String symptom, String email, long mobile) {
        System.out.println("Patient registering through Mobile App...");
        reception.book(patientName, symptom, email, mobile);
    }
}