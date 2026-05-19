/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hospitalsystem;
import java.util.Scanner;
/**
 *
 * @author bedo
 */
public class HospitalSystem {

    
    public static void main(String[] args) {
      
        
   

        
        
    
        

        
         Hospitalsys hospital = new Hospitalsys();
        Scanner input = new Scanner(System.in);

        
        
     




   

      
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n========== HOSPITAL SYSTEM ==========");
            System.out.println("1. Doctors");
            System.out.println("2. Nurses");
            System.out.println("3. Patients");
            System.out.println("4. Departments");
            System.out.println("5. Appointments");
            System.out.println("6. Rooms");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            int choice = sc.nextInt();

            switch (choice) {

                // ================= DOCTORS =================
                case 1 -> {
                    System.out.println("\n1.Add \n2.Remove \n3.Search \n4.Display All");
                    int c = sc.nextInt();

                    if (c == 1) {
                        System.out.print("ID: "); int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Name: "); String name = sc.nextLine();
                        System.out.print("Age: "); int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Gender: "); String gender = sc.nextLine();
                        System.out.print("Specialization: "); String spec = sc.nextLine();
                        System.out.print("Salary: "); double salary = sc.nextDouble();
                        sc.nextLine();
                        System.out.print("Job Level: "); String level = sc.nextLine();

                        hospital.addDoctor(new Doctor(id, name, gender, age, spec, salary, level));
                        System.out.println("Doctor Added Successfully");
                    }

                    else if (c == 2) {
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        hospital.removeDoctor(id);
                        System.out.println("Doctor Removed Successfully");
                    }

                    else if (c == 3) {
                        System.out.print("ID: ");
                        int id = sc.nextInt();

                        Doctor d = hospital.searchDoctor(id);

                        if (d != null) {
                            System.out.println("ID: " + d.getId());
                            System.out.println("Name: " + d.getName());
                            System.out.println("Age: " + d.getAge());
                            System.out.println("Gender: " + d.getGender());
                            System.out.println("Specialization: " + d.getSpecialization());
                            System.out.println("Salary: " + d.getSalary());
                            System.out.println("Level: " + d.getJobLevel());
                        } else {
                            System.out.println("Not Found");
                        }
                    }

                    else if (c == 4) {
                        hospital.displayAllDoctors();
                    }
                }

                // ================= NURSES =================
                case 2 -> {
                    System.out.println("\n1.Add \n2.Remove \n3.Search \n4.Display All");
                    int c = sc.nextInt();

                    if (c == 1) {
                        System.out.print("ID: "); int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Name: "); String name = sc.nextLine();
                        System.out.print("Age: "); int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Gender: "); String gender = sc.nextLine();
                        System.out.print("Shift: "); String shift = sc.nextLine();
                        System.out.print("Experience: "); int exp = sc.nextInt();

                        hospital.addNurse(new Nurse(id, name, gender, age, shift, exp));
                        System.out.println("Nurse Added Successfully");
                    }

                    else if (c == 2) {
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        hospital.removeNurse(id);
                        System.out.println("Nurse Removed Successfully");
                    }

                    else if (c == 3) {
                        System.out.print("ID: ");
                        int id = sc.nextInt();

                        Nurse n = hospital.searchNurse(id);

                        if (n != null) {
                            System.out.println("ID: " + n.getId());
                            System.out.println("Name: " + n.getName());
                            System.out.println("Age: " + n.getAge());
                            System.out.println("Gender: " + n.getGender());
                            System.out.println("Shift: " + n.getShift());
                            System.out.println("Experience: " + n.getYearsOfExperience());
                        } else {
                            System.out.println("Not Found");
                        }
                    }

                    else if (c == 4) {
                        hospital.displayAllNurses();
                    }
                }

                // ================= PATIENTS =================
                case 3 -> {
                    System.out.println("\n1.Add \n2.Remove \n3.Search \n4.Display All");
                    int c = sc.nextInt();

                    if (c == 1) {
                        System.out.print("ID: "); int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Name: "); String name = sc.nextLine();
                        System.out.print("Age: "); int age = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Gender: "); String gender = sc.nextLine();
                        sc.nextLine();
                        System.out.print("Disease: "); String disease = sc.nextLine();

                        System.out.print("Blood Type: "); String blood = sc.nextLine();
                        System.out.print("Allergies: "); String allergies = sc.nextLine();
                        System.out.print("Diagnosis: "); String diagnosis = sc.nextLine();

                        MedicalRecord mr = new MedicalRecord(blood, allergies, diagnosis);

                        hospital.addPatient(new Patient(id, name, gender, age, disease, mr));
                        System.out.println("Patient Added Successfully");
                    }

                    else if (c == 2) {
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        hospital.removePatient(id);
                        System.out.println("Patient Removed Successfully");
                    }

                    else if (c == 3) {
                        System.out.print("ID: ");
                        int id = sc.nextInt();

                        Patient p = hospital.searchPatient(id);

                        if (p != null) {
                            System.out.println("ID: " + p.getId());
                            System.out.println("Name: " + p.getName());
                            System.out.println("Age: " + p.getAge());
                            System.out.println("Gender: " + p.getGender());
                            System.out.println("Disease: " + p.getDisease());
                        } else {
                            System.out.println("Not Found");
                        }
                    }

                    else if (c == 4) {
                        hospital.displayAllPatients();
                    }
                }

                // ================= DEPARTMENTS =================
                case 4 -> {
                    System.out.println("\n1.Add \n2.Display All");
                    int c = sc.nextInt();

                    if (c == 1) {
                        sc.nextLine();
                        System.out.print("Department Name: ");
                        String name = sc.nextLine();

                        hospital.addDepartment(new Department(name));
                        System.out.println("Department Added Successfully");
                    }

                    else if (c == 2) {
                        hospital.displayAllDepartments();
                    }
                }

                // ================= APPOINTMENTS =================
                case 5 -> {
                    System.out.println("\n1.Add \n2.Display All");
                    int c = sc.nextInt();

                    if (c == 1) {
                        System.out.print("ID: "); int id = sc.nextInt();
                        System.out.print("Patient ID: "); int pid = sc.nextInt();
                        System.out.print("Doctor ID: "); int did = sc.nextInt();

                        Patient p = hospital.searchPatient(pid);
                        Doctor d = hospital.searchDoctor(did);

                        if (p == null || d == null) {
                            System.out.println("Invalid IDs");
                            break;
                        }

                        sc.nextLine();
                        System.out.print("Date: "); String date = sc.nextLine();
                        System.out.print("Time: "); String time = sc.nextLine();

                        hospital.createAppointment(new Appointment(id, p, d, date, time));
                        System.out.println("Appointment Created Successfully");
                    }

                    else if (c == 2) {
                        hospital.displayAllAppointments();
                    }
                }

                // ================= ROOMS =================
                case 6 -> {
                    System.out.println("\n1.Add \n2.Remove \n3.Search \n4.Display \n5.Assign \n6.Discharge");
                    int c = sc.nextInt();

                    if (c == 1) {
                        System.out.print("Room Number: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Type: ");
                        String type = sc.nextLine();

                        hospital.addRoom(new room(id, type));
                        System.out.println("Room Added Successfully");
                    }

                    else if (c == 2) {
                        System.out.print("Room Number: ");
                        int id = sc.nextInt();
                        hospital.removeRoom(id);
                        System.out.println("Room Removed Successfully");
                    }

                    else if (c == 3) {
                        System.out.print("Room Number: ");
                        int id = sc.nextInt();

                        room r = hospital.searchRoom(id);

                        if (r != null) {
                            r.displayRoom();
                        } else {
                            System.out.println("Not Found");
                        }
                    }

                    else if (c == 4) {
                        hospital.displayAllRooms();
                    }

                    else if (c == 5) {
                        System.out.print("Room Number: ");
                        int rid = sc.nextInt();
                        System.out.print("Patient ID: ");
                        int pid = sc.nextInt();

                        hospital.assignPatientToRoom(rid, pid);
                        System.out.println("Patient Assigned Successfully");
                    }

                    else if (c == 6) {
                        System.out.print("Room Number: ");
                        int rid = sc.nextInt();

                        hospital.dischargeRoom(rid);
                        System.out.println("Room Discharged Successfully");
                    }
                }

                case 0 -> {
                    System.out.println("Exiting System...");
                    return;
                }

                default -> System.out.println("Invalid Choice");
            }
        }
    }
}
    