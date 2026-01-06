public class Patient extends Person {
    public Patient(String name, int age) {
        super(name, age);
    }

    public void bookAppointment(Appointment appointment) {
        System.out.println(name + " booked an appointment on " + appointment.date + " at " + appointment.time);
    }
}
