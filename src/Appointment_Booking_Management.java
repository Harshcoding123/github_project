import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.*;

 sealed interface AppoinmentStatus permits Booked,Canceled{

 }
 record Booked()implements AppoinmentStatus{}
record Canceled() implements AppoinmentStatus{}



record Appoinment(
        int appointmentId,
        String patientName,
        String doctorName,
        LocalDate appointmentDate,
        LocalTime appointmentTime,
        int fee
//        AppoinmentStatus status


){};
public class Appointment_Booking_Management {

    // Doctor Record
    record Doctor(int id, String name, String specialization, int fee) {}

    // Patient Record
    record Patient(int id, String name, int age) {}

    // Predefined Doctors
    static List<Doctor> doctors = List.of(
            new Doctor(101, "Dr. Amit", "Cardiologist", 800),
            new Doctor(102, "Dr. Priya", "Dermatologist", 600),
            new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
            new Doctor(104, "Dr. Neha", "Dentist", 500),
            new Doctor(105, "Dr. Karan", "Orthopedic", 700)
    );

    static Map<Integer, Patient> patients = Map.of(
            1, new Patient(1, "Rahul", 22),
            2, new Patient(2, "Aman", 25),
            3, new Patient(3, "Priya", 21)
    );

    public static void main(String[] args) {

    }

}
