package Day12;

class Person {
    int id;
    String name;

    Person(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

class Doctor extends Person {

    String specialization;

    Doctor(int id, String name, String specialization) {
        super(id, name);
        this.specialization = specialization;
    }
}

class Patient extends Person {

    String disease;

    Patient(int id, String name, String disease) {
        super(id, name);
        this.disease = disease;
    }
}

class Appointment {

    Doctor doctor;
    Patient patient;
    String appointmentDate;
    double consultationFee;
    boolean available = true;

    Appointment(Doctor doctor, Patient patient,
                String appointmentDate,
                double consultationFee) {

        this.doctor = doctor;
        this.patient = patient;
        this.appointmentDate = appointmentDate;
        this.consultationFee = consultationFee;
    }

    void bookAppointment() {

        if (available) {
            available = false;
            System.out.println("Appointment Booked Successfully");
        } else {
            System.out.println("Appointment Slot Not Available");
        }
    }

    void displayDetails() {

        System.out.println("\nAppointment Details");
        System.out.println("Doctor: " + doctor.name);
        System.out.println("Specialization: " + doctor.specialization);
        System.out.println("Patient: " + patient.name);
        System.out.println("Disease: " + patient.disease);
        System.out.println("Date: " + appointmentDate);
        System.out.println("Consultation Fee: ₹" + consultationFee);
    }
}

public class D12T28 {

    public static void main(String[] args) {

        Doctor d1 = new Doctor(101, "Dr. Anitha", "Cardiologist");

        Patient p1 = new Patient(201, "Kishu", "Fever");

        Appointment a1 =
                new Appointment(d1, p1,
                        "08-12-2026",
                        500);

        a1.bookAppointment();

        a1.displayDetails();

        // Try booking again
        a1.bookAppointment();
    }
}