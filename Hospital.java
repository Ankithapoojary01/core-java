class Hospital {
    Doctor doctor = new Doctor();
    Nurse nurse = new Nurse();
    void bookAppointment(String patientName, String symptom) {
        System.out.println("Appointment booked for " + patientName + " at Hospital");
        nurse.basicCheck(patientName, symptom, 120, false);
        doctor.treat(patientName, symptom);
    }
}