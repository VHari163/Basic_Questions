
import java.util.Scanner;

// Parent Class
class Person {

    private int id;
    private String name;
    private int age;

    Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    void displayDetails() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

// Doctor Class
class Doctor extends Person {

    private String specialization;
    private double consultationFee;

    Doctor(int id, String name, int age,
           String specialization, double consultationFee) {

        super(id, name, age);

        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    void displayDetails() {
        System.out.println("\n----- DOCTOR DETAILS -----");
        super.displayDetails();
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: Rs." + consultationFee);
    }
}

// Patient Class
class Patient extends Person {

    private String disease;

    Patient(int id, String name, int age, String disease) {
        super(id, name, age);
        this.disease = disease;
    }

    public String getDisease() {
        return disease;
    }

    @Override
    void displayDetails() {
        System.out.println("\n----- PATIENT DETAILS -----");
        super.displayDetails();
        System.out.println("Disease: " + disease);
    }
}

// Appointment Class
class Appointment {

    private Doctor doctor;
    private Patient patient;
    private String appointmentDate;
    private String appointmentTime;
    private double consultationFee;

    Appointment(Doctor doctor, Patient patient,
                String appointmentDate, String appointmentTime) {

        this.doctor = doctor;
        this.patient = patient;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.consultationFee = doctor.getConsultationFee();
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    void displayAppointmentDetails() {

        System.out.println("\n===== APPOINTMENT DETAILS =====");

        System.out.println("Doctor Name: " + doctor.getName());
        System.out.println("Specialization: "
                + doctor.getSpecialization());

        System.out.println("Patient Name: " + patient.getName());
        System.out.println("Patient Disease: " + patient.getDisease());

        System.out.println("Appointment Date: " + appointmentDate);
        System.out.println("Appointment Time: " + appointmentTime);

        System.out.println("Consultation Fee: Rs." + consultationFee);

        System.out.println("Appointment Status: Confirmed");
    }
}

// Hospital Class
class Hospital {

    private Appointment[] appointments;
    private int appointmentCount;

    Hospital() {
        appointments = new Appointment[10];
        appointmentCount = 0;
    }

    boolean isSlotAvailable(Doctor doctor, Patient patient,
                            String date, String time) {

        for (int i = 0; i < appointmentCount; i++) {

            Appointment appointment = appointments[i];

            boolean sameDate = appointment.getAppointmentDate()
                    .equals(date);

            boolean sameTime = appointment.getAppointmentTime()
                    .equals(time);

            if (sameDate && sameTime) {

                // Doctor cannot have two appointments at the same time
                if (appointment.getDoctor().getId() == doctor.getId()) {
                    return false;
                }

                // Patient cannot have two appointments at the same time
                if (appointment.getPatient().getId() == patient.getId()) {
                    return false;
                }
            }
        }

        return true;
    }

    void bookAppointment(Doctor doctor, Patient patient,
                         String date, String time) {

        if (appointmentCount == appointments.length) {
            System.out.println("Appointment limit reached.");
            return;
        }

        if (!isSlotAvailable(doctor, patient, date, time)) {
            System.out.println("Appointment slot is unavailable.");
            return;
        }

        appointments[appointmentCount] =
                new Appointment(doctor, patient, date, time);

        appointmentCount++;

        System.out.println("Appointment booked successfully!");
    }

    void displayAppointments() {

        if (appointmentCount == 0) {
            System.out.println("No appointments available.");
            return;
        }

        System.out.println("\n===== HOSPITAL APPOINTMENT REPORT =====");

        for (int i = 0; i < appointmentCount; i++) {
            appointments[i].displayAppointmentDetails();
        }
    }
}

// Main Class
public class HospitalManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Hospital hospital = new Hospital();

        // Creating Doctor Objects
        Doctor doctor1 = new Doctor(
                101, "Dr. Kumar", 45, "Cardiologist", 800
        );

        Doctor doctor2 = new Doctor(
                102, "Dr. Priya", 38, "Dermatologist", 600
        );

        // Creating Patient Objects
        Patient patient1 = new Patient(
                201, "Hari", 21, "Fever"
        );

        Patient patient2 = new Patient(
                202, "Ravi", 25, "Skin Allergy"
        );

        int choice;

        do {

            System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
            System.out.println("1. Display Doctors");
            System.out.println("2. Display Patients");
            System.out.println("3. Book Appointment");
            System.out.println("4. Display Appointments");
            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    doctor1.displayDetails();
                    doctor2.displayDetails();
                    break;

                case 2:
                    patient1.displayDetails();
                    patient2.displayDetails();
                    break;

                case 3:

                    System.out.println("\nSelect Doctor:");
                    System.out.println("101. Dr. Kumar");
                    System.out.println("102. Dr. Priya");

                    System.out.print("Enter Doctor ID: ");
                    int doctorId = sc.nextInt();

                    Doctor selectedDoctor = null;

                    if (doctorId == 101) {
                        selectedDoctor = doctor1;
                    } else if (doctorId == 102) {
                        selectedDoctor = doctor2;
                    } else {
                        System.out.println("Doctor not found.");
                        break;
                    }

                    System.out.println("\nSelect Patient:");
                    System.out.println("201. Hari");
                    System.out.println("202. Ravi");

                    System.out.print("Enter Patient ID: ");
                    int patientId = sc.nextInt();

                    Patient selectedPatient = null;

                    if (patientId == 201) {
                        selectedPatient = patient1;
                    } else if (patientId == 202) {
                        selectedPatient = patient2;
                    } else {
                        System.out.println("Patient not found.");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Appointment Date (DD-MM-YYYY): ");
                    String date = sc.nextLine();

                    System.out.print("Enter Appointment Time (HH:MM): ");
                    String time = sc.nextLine();

                    hospital.bookAppointment(
                            selectedDoctor,
                            selectedPatient,
                            date,
                            time
                    );

                    break;

                case 4:
                    hospital.displayAppointments();
                    break;

                case 5:
                    System.out.println("Thank You for Using Hospital System.");
                    break;

                default:
                    System.out.println("Invalid Choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
