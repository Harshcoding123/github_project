import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;

public class Main {

   record Doctor(int id, String DoctorName, String Specialization, int Fee){}

    record Patient (int id ,String name,int age){}

    public static void main(String[] args) {

       //Store predefined records using List.of() and Map.of()
       List<Doctor>doctor= List.of(
               new Doctor(101,"dr.Amit","Cardiologist ",800),
               new Doctor(102, "Dr. Priya", "Dermatologist", 600),
               new Doctor(103, "Dr. Rahul", "Neurologist", 1000),
               new Doctor(104, "Dr. Neha", "Dentist", 500),
               new Doctor(105, "Dr. Karan", "Orthopedic", 700)
       );
       Map<Integer,Patient>patient= Map.of(
               1,new Patient(1,"Rahul",22),
               2, new Patient(2, "Aman", 25),
               3, new Patient(3, "Priya", 21)

       );

       //Display doctor details
        Consumer<Doctor>displatDoctor= System.out::println;


        //Display all doctor
        doctor.stream()
                        .forEach(displatDoctor);

        //search doctor by name
        Function<Doctor,String>getName=n->n.DoctorName;

        //3. Search patients by Patient ID




       //Search doctors by specialization
        doctor.stream()
                .filter(n->n.Specialization.equals("Cardiologist"))
                .forEach(System.out::println);

        //Filter doctors with consultation fees above ₹600
        doctor.stream()
                .filter(n->n.Fee>600)
                .forEach(System.out::println);


        //Sort doctors by consultation fee
        doctor.stream()
                .sorted(Comparator.comparingInt(Doctor::Fee))
                .forEach(System.out::println);









    }
}