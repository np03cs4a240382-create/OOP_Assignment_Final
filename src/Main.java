public class Main {
    public static void main(String[] args) {
        Patient p = new Patient("Nishan", 25);
        Doctor d = new Doctor("Dr. saugat", 35);
        Appointment a = new Appointment("2026-01-10", "10:00 AM");
        Treatment t = new Treatment("Medication");

        p.bookAppointment(a);
        d.prescribeTreatment(p, t);

        a.viewAppointmentDetails();
        t.viewTreatmentDetails();
    }
}
