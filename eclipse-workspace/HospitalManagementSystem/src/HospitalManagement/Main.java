package HospitalManagement;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	
	

	

	    static ArrayList<Patient> patients = new ArrayList<>();
	    static ArrayList<Doctor> doctors = new ArrayList<>();
	    static ArrayList<Appointment> appointments = new ArrayList<>();

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        while (true) {

	            System.out.println("===== Hospital Management System =====");
	            System.out.println("1. Add Patient");
	            System.out.println("2. View Patients");
	            System.out.println("3. Add Doctor");
	            System.out.println("4. View Doctors");
	            System.out.println("5. Book Appointment");
	            System.out.println("6. View Appointments");
	            System.out.println("7. Exit");
	            System.out.print("Enter choice: ");

	            int choice = sc.nextInt();

	            switch (choice) {

	                case 1:
	                    addPatient(sc);
	                    break;

	                case 2:
	                    viewPatients();
	                    break;

	                case 3:
	                    addDoctor(sc);
	                    break;

	                case 4:
	                    viewDoctors();
	                    break;

	                case 5:
	                    bookAppointment(sc);
	                    break;

	                case 6:
	                    viewAppointments();
	                    break;

	                case 7:
	                    System.out.println("Thank You!");
	                    System.exit(0);

	                default:
	                    System.out.println("Invalid choice!");
	            }
	        }
	    }

	    static void addPatient(Scanner sc) {
	        System.out.print("Enter Patient ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Age: ");
	        int age = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Disease: ");
	        String disease = sc.nextLine();

	        patients.add(new Patient(id, name, age, disease));
	        System.out.println("Patient Added Successfully!");
	    }

	    static void viewPatients() {
	        for (Patient p : patients) {
	            p.display();
	        }
	    }

	    static void addDoctor(Scanner sc) {
	        System.out.print("Enter Doctor ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Specialization: ");
	        String specialization = sc.nextLine();

	        doctors.add(new Doctor(id, name, specialization));
	        System.out.println("Doctor Added Successfully!");
	    }

	    static void viewDoctors() {
	        for (Doctor d : doctors) {
	            d.display();
	        }
	    }

	    static void bookAppointment(Scanner sc) {
	        System.out.print("Enter Patient ID: ");
	        int pid = sc.nextInt();

	        System.out.print("Enter Doctor ID: ");
	        int did = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Appointment Date: ");
	        String date = sc.nextLine();

	        appointments.add(new Appointment(pid, did, date));
	        System.out.println("Appointment Booked Successfully!");
	    }

	    static void viewAppointments() {
	        for (Appointment a : appointments) {
	            a.display();
	        }
	    }
	}



