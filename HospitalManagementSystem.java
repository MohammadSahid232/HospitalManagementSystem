/**
 * Hospital Management System
 * Single-file implementation for Patients, Doctors, Appointments, and Treatments.
 */

/**
 * Parent class representing a person in the hospital.
 */
class Person {
    protected int personID;
    protected String name;
    protected int age;
    protected String gender;
    protected String address;
    protected String contactDetails;

    public Person(int personID, String name, int age, String gender, String address, String contactDetails) {
        this.personID = personID;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.address = address;
        this.contactDetails = contactDetails;
    }

    public String getName() {
        return name;
    }

    /**
     * Displays personal details of the person.
     */
    public void viewPersonalDetails() {
        System.out.println("ID: " + personID + ", Name: " + name + ", Age: " + age +
                ", Gender: " + gender + ", Address: " + address + ", Contact: " + contactDetails);
    }
}

/**
 * Patient class inherits from Person.
 */
class Patient extends Person {
    private int patientID;

    public Patient(int personID, String name, int age, String gender, String address, String contactDetails, int patientID) {
        super(personID, name, age, gender, address, contactDetails);
        this.patientID = patientID;
    }

    /**
     * Books an appointment with a doctor.
     */
    public Appointment bookAppointment(Doctor doctor, String date, String time) {
        Appointment appointment = new Appointment(Appointment.generateID(), date, time, this, doctor);
        System.out.println("Appointment booked successfully with Dr. " + doctor.getName() + " on " + date + " at " + time);
        return appointment;
    }

    public int getPatientID() {
        return patientID;
    }
}

/**
 * Doctor class inherits from Person.
 */
class Doctor extends Person {
    private int doctorID;
    private String department;

    public Doctor(int personID, String name, int age, String gender, String address, String contactDetails, int doctorID, String department) {
        super(personID, name, age, gender, address, contactDetails);
        this.doctorID = doctorID;
        this.department = department;
    }

    /**
     * Views patient details.
     */
    public void seePatientDetails(Patient patient) {
        System.out.println("Viewing patient details:");
        patient.viewPersonalDetails();
    }

    /**
     * Prescribes treatment to a patient.
     */
    public Treatment prescribeTreatment(String type, String description) {
        Treatment treatment = new Treatment(Treatment.generateID(), type, description);
        System.out.println("Prescribed treatment: " + type + " - " + description);
        return treatment;
    }

    public int getDoctorID() {
        return doctorID;
    }

    public String getDepartment() {
        return department;
    }
}

/**
 * Appointment class represents appointments between patients and doctors.
 */
class Appointment {
    private static int counter = 1; // for generating unique IDs
    private int appointmentID;
    private String appointmentDate;
    private String appointmentTime;
    private Patient patient;
    private Doctor doctor;

    public Appointment(int appointmentID, String appointmentDate, String appointmentTime, Patient patient, Doctor doctor) {
        this.appointmentID = appointmentID;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
        this.patient = patient;
        this.doctor = doctor;
    }

    public static int generateID() {
        return counter++;
    }

    /**
     * Reschedules the appointment.
     */
    public void rescheduleAppointment(String newDate, String newTime) {
        appointmentDate = newDate;
        appointmentTime = newTime;
        System.out.println("Appointment rescheduled to " + appointmentDate + " at " + appointmentTime);
    }

    /**
     * Cancels the appointment.
     */
    public void cancelAppointment() {
        System.out.println("Appointment with ID " + appointmentID + " cancelled.");
    }

    /**
     * Displays appointment details.
     */
    public void viewAppointmentDetails() {
        System.out.println("Appointment ID: " + appointmentID +
                ", Date: " + appointmentDate +
                ", Time: " + appointmentTime +
                ", Patient: " + patient.getName() +
                ", Doctor: " + doctor.getName());
    }
}

/**
 * Treatment class represents treatments prescribed to patients.
 */
class Treatment {
    private static int counter = 1; // for generating unique treatment IDs
    private int treatmentID;
    private String type;
    private String description;

    public Treatment(int treatmentID, String type, String description) {
        this.treatmentID = treatmentID;
        this.type = type;
        this.description = description;
    }

    public static int generateID() {
        return counter++;
    }

    /**
     * Updates the description of the treatment.
     */
    public void updateDescription(String newDescription) {
        description = newDescription;
        System.out.println("Treatment description updated to: " + description);
    }

    /**
     * Views treatment details.
     */
    public void viewTreatmentDetails() {
        System.out.println("Treatment ID: " + treatmentID + ", Type: " + type + ", Description: " + description);
    }
}

/**
 * Main class to demonstrate the Hospital Management System.
 */
public class HospitalManagementSystem {
    public static void main(String[] args) {
        // Sample data
        Patient patient1 = new Patient(1, "Ram", 30, "Male", "Kathmandu", "9800000000", 101);
        Doctor doctor1 = new Doctor(1, "Dr. Sita", 45, "Female", "Kathmandu", "9811111111", 201, "Cardiology");

        // Booking an appointment
        Appointment appointment1 = patient1.bookAppointment(doctor1, "2026-01-05", "10:00 AM");
        appointment1.viewAppointmentDetails();

        // Doctor prescribes treatment
        Treatment treatment1 = doctor1.prescribeTreatment("Medication", "Blood pressure medication for 2 weeks");
        treatment1.viewTreatmentDetails();

        // Reschedule appointment
        appointment1.rescheduleAppointment("2026-01-06", "11:00 AM");
        appointment1.viewAppointmentDetails();

        // Cancel appointment
        appointment1.cancelAppointment();

        // View patient details by doctor
        doctor1.seePatientDetails(patient1);
    }
}
