import java.util.*;

class Person {
    String name;
    Person(String name) { this.name = name; }
}

class Patient extends Person {
    int id;
    Patient(int id, String name) { super(name); this.id = id; }
}

class Doctor extends Person {
    int id;
    Doctor(int id, String name) { super(name); this.id = id; }
}

class Appointment {
    Patient p; Doctor d; String date;
    Appointment(Patient p, Doctor d, String date) { this.p = p; this.d = d; this.date = date; }
}

class Hospital {
    List<Patient> patients = new ArrayList<>();
    List<Doctor> doctors = new ArrayList<>();
    List<Appointment> appts = new ArrayList<>();

    void registerPatient(Patient p) { patients.add(p); }
    void registerDoctor(Doctor d) { doctors.add(d); }
    void bookAppointment(Patient p, Doctor d, String date) {
        appts.add(new Appointment(p, d, date));
        System.out.println("Appointment booked for " + p.name + " with Dr. " + d.name + " on " + date);
    }
    void displayAppointments() {
        for (Appointment a : appts)
            System.out.println("Patient: " + a.p.name + " Doctor: " + a.d.name + " Date: " + a.date);
    }
}

public class HospitalSystem {
    public static void main(String[] args) {
        Hospital h = new Hospital();
        Patient p = new Patient(1, "Rahul");
        Doctor d = new Doctor(101, "Ananya");
        h.registerPatient(p);
        h.registerDoctor(d);
        h.bookAppointment(p, d, "25-08-2026");
        h.displayAppointments();
    }
}
