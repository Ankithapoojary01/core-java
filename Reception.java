class Reception {
    Hospital hospital = new Hospital();
    void book(String patientName, String symptom, String email, long mobile) {
        System.out.println("Reception booking details:");
        System.out.println("Name: " + patientName);
        System.out.println("Email: " + email);
        System.out.println("Mobile: " + mobile);
        hospital.bookAppointment(patientName, symptom);
    }
}