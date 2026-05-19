/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalsystem;

import javax.swing.*;
import java.awt.*;

public class HospitalGUI {

    private Hospitalsys hospital;

    // ================= CONSTRUCTOR =================
    public HospitalGUI() {

        hospital = new Hospitalsys();

        JFrame frame = new JFrame("Hospital Management System");

        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new GridLayout(7, 1, 10, 10));

        JButton doctorsBtn = new JButton("Doctors");
        JButton nursesBtn = new JButton("Nurses");
        JButton patientsBtn = new JButton("Patients");
        JButton departmentsBtn = new JButton("Departments");
        JButton appointmentsBtn = new JButton("Appointments");
        JButton roomsBtn = new JButton("Rooms");
        JButton exitBtn = new JButton("Exit");

        frame.add(doctorsBtn);
        frame.add(nursesBtn);
        frame.add(patientsBtn);
        frame.add(departmentsBtn);
        frame.add(appointmentsBtn);
        frame.add(roomsBtn);
        frame.add(exitBtn);

        doctorsBtn.addActionListener(e -> doctorsMenu());
        nursesBtn.addActionListener(e -> nursesMenu());
        patientsBtn.addActionListener(e -> patientsMenu());
        departmentsBtn.addActionListener(e -> departmentsMenu());
        appointmentsBtn.addActionListener(e -> appointmentsMenu());
        roomsBtn.addActionListener(e -> roomsMenu());

        exitBtn.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }

    // ================= DOCTORS =================
    private void doctorsMenu() {

        String[] options = {"Add", "Remove", "Search", "Display All"};

        int choice = JOptionPane.showOptionDialog(null, "Doctors Menu", "Doctors",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]);

        switch (choice) {

            case 0 -> {
                try {
                    int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
                    String name = JOptionPane.showInputDialog("Name");
                    int age = Integer.parseInt(JOptionPane.showInputDialog("Age"));
                    String gender = JOptionPane.showInputDialog("Gender");
                    String spec = JOptionPane.showInputDialog("Specialization");
                    double salary = Double.parseDouble(JOptionPane.showInputDialog("Salary"));
                    String level = JOptionPane.showInputDialog("Job Level");

                    hospital.addDoctor(new Doctor(id, name, gender, age, spec, salary, level));
                    JOptionPane.showMessageDialog(null, "Doctor Added Successfully");

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Invalid Input");
                }
            }

            case 1 -> {
                int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
                hospital.removeDoctor(id);
                JOptionPane.showMessageDialog(null, "Doctor Removed Successfully");
            }

            case 2 -> {
                int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
                Doctor d = hospital.searchDoctor(id);

                JOptionPane.showMessageDialog(null,
                        d != null ? formatDoctor(d) : "Not Found");
            }

            case 3 -> {
                StringBuilder sb = new StringBuilder();
                for (Doctor d : hospital.getDoctorsList()) {
                    sb.append(formatDoctor(d)).append("\n----------------\n");
                }
                JOptionPane.showMessageDialog(null, sb.toString());
            }
        }
    }

    private String formatDoctor(Doctor d) {
        return "Doctor ID: " + d.getId() +
                "\nName: " + d.getName() +
                "\nAge: " + d.getAge() +
                "\nGender: " + d.getGender() +
                "\nSpecialization: " + d.getSpecialization() +
                "\nSalary: " + d.getSalary() +
                "\nJob Level: " + d.getJobLevel();
    }

    // ================= NURSES =================
    private void nursesMenu() {

        String[] options = {"Add", "Remove", "Search", "Display All"};

        int choice = JOptionPane.showOptionDialog(null, "Nurses Menu", "Nurses",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]);

        switch (choice) {

            case 0 -> {
                try {
                    int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
                    String name = JOptionPane.showInputDialog("Name");
                    int age = Integer.parseInt(JOptionPane.showInputDialog("Age"));
                    String gender = JOptionPane.showInputDialog("Gender");
                    String shift = JOptionPane.showInputDialog("Shift");
                    int exp = Integer.parseInt(JOptionPane.showInputDialog("Experience"));

                    hospital.addNurse(new Nurse(id, name, gender, age, shift, exp));
                    JOptionPane.showMessageDialog(null, "Nurse Added Successfully");

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Invalid Input");
                }
            }

            case 1 -> {
                int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
                hospital.removeNurse(id);
                JOptionPane.showMessageDialog(null, "Nurse Removed Successfully");
            }

            case 2 -> {
                int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
                Nurse n = hospital.searchNurse(id);

                JOptionPane.showMessageDialog(null,
                        n != null ? formatNurse(n) : "Not Found");
            }

            case 3 -> {
                StringBuilder sb = new StringBuilder();
                for (Nurse n : hospital.getNursesList()) {
                    sb.append(formatNurse(n)).append("\n----------------\n");
                }
                JOptionPane.showMessageDialog(null, sb.toString());
            }
        }
    }

    private String formatNurse(Nurse n) {
        return "Nurse ID: " + n.getId() +
                "\nName: " + n.getName() +
                "\nAge: " + n.getAge() +
                "\nGender: " + n.getGender() +
                "\nShift: " + n.getShift() +
                "\nExperience: " + n.getYearsOfExperience();
    }

    // ================= PATIENTS =================
    private void patientsMenu() {

        String[] options = {"Add", "Remove", "Search", "Display All"};

        int choice = JOptionPane.showOptionDialog(null, "Patients Menu", "Patients",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]);

        switch (choice) {

            case 0 -> {
                try {
                    int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
                    String name = JOptionPane.showInputDialog("Name");
                    int age = Integer.parseInt(JOptionPane.showInputDialog("Age"));
                    String gender = JOptionPane.showInputDialog("Gender");
                    String disease = JOptionPane.showInputDialog("Disease");

                    String blood = JOptionPane.showInputDialog("Blood Type");
                    String allergies = JOptionPane.showInputDialog("Allergies");
                    String diagnosis = JOptionPane.showInputDialog("Diagnosis");

                    MedicalRecord mr = new MedicalRecord(blood, allergies, diagnosis);

                    hospital.addPatient(new Patient(id, name, gender, age, disease, mr));
                    JOptionPane.showMessageDialog(null, "Patient Added Successfully");

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Invalid Input");
                }
            }

            case 1 -> {
                int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
                hospital.removePatient(id);
                JOptionPane.showMessageDialog(null, "Patient Removed Successfully");
            }

            case 2 -> {
                int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
                Patient p = hospital.searchPatient(id);

                JOptionPane.showMessageDialog(null,
                        p != null ? formatPatient(p) : "Not Found");
            }

            case 3 -> {
                StringBuilder sb = new StringBuilder();
                for (Patient p : hospital.getPatientsList()) {
                    sb.append(formatPatient(p)).append("\n----------------\n");
                }
                JOptionPane.showMessageDialog(null, sb.toString());
            }
        }
    }

    private String formatPatient(Patient p) {
        return "Patient ID: " + p.getId() +
                "\nName: " + p.getName() +
                "\nAge: " + p.getAge() +
                "\nGender: " + p.getGender() +
                "\nDisease: " + p.getDisease();
    }

    // ================= DEPARTMENTS =================
    private void departmentsMenu() {

        String[] options = {"Add", "Display All"};

        int choice = JOptionPane.showOptionDialog(null, "Departments Menu", "Departments",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]);

        switch (choice) {

            case 0 -> {
                String name = JOptionPane.showInputDialog("Department Name");
                hospital.addDepartment(new Department(name));
                JOptionPane.showMessageDialog(null, "Department Added Successfully");
            }

            case 1 -> {
                StringBuilder sb = new StringBuilder();
                for (Department d : hospital.getDepartmentsList()) {
                    sb.append("Department: ")
                      .append(d.getDepartmentName())
                      .append("\n----------------\n");
                }
                JOptionPane.showMessageDialog(null, sb.toString());
            }
        }
    }

    // ================= APPOINTMENTS =================
    private void appointmentsMenu() {

        String[] options = {"Add", "Display All"};

        int choice = JOptionPane.showOptionDialog(null, "Appointments Menu", "Appointments",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]);

        switch (choice) {

            case 0 -> {
                try {
                    int id = Integer.parseInt(JOptionPane.showInputDialog("ID"));
                    int pid = Integer.parseInt(JOptionPane.showInputDialog("Patient ID"));
                    int did = Integer.parseInt(JOptionPane.showInputDialog("Doctor ID"));

                    Patient p = hospital.searchPatient(pid);
                    Doctor d = hospital.searchDoctor(did);

                    if (p == null || d == null) {
                        JOptionPane.showMessageDialog(null, "Invalid IDs");
                        return;
                    }

                    String date = JOptionPane.showInputDialog("Date");
                    String time = JOptionPane.showInputDialog("Time");

                    hospital.createAppointment(new Appointment(id, p, d, date, time));
                    JOptionPane.showMessageDialog(null, "Appointment Created Successfully");

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(null, "Invalid Input");
                }
            }

            case 1 -> {
                StringBuilder sb = new StringBuilder();
                for (Appointment a : hospital.getAppointmentsList()) {
                    sb.append("Appointment ID: ").append(a.getAppointmentId())
                      .append("\nPatient: ").append(a.getPatient().getName())
                      .append("\nDoctor: ").append(a.getDoctor().getName())
                      .append("\nDate: ").append(a.getDate())
                      .append("\nTime: ").append(a.getTime())
                      .append("\n----------------\n");
                }
                JOptionPane.showMessageDialog(null, sb.toString());
            }
        }
    }

    // ================= ROOMS =================
    private void roomsMenu() {

        String[] options = {"Add Room", "Remove Room", "Search Room", "Display All", "Assign", "Discharge"};

        int choice = JOptionPane.showOptionDialog(null, "Rooms Menu", "Rooms",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                null, options, options[0]);

        switch (choice) {

            case 0 -> {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Room Number"));
                String type = JOptionPane.showInputDialog("Type");

                hospital.addRoom(new room(id, type));
                JOptionPane.showMessageDialog(null, "Room Added Successfully");
            }

            case 1 -> {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Room Number"));
                hospital.removeRoom(id);
                JOptionPane.showMessageDialog(null, "Room Removed Successfully");
            }

            case 2 -> {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Room Number"));
                room r = hospital.searchRoom(id);

                JOptionPane.showMessageDialog(null,
                        r != null ? "Room " + r.getRoomNumber() + "\nType: " + r.getType()
                                : "Not Found");
            }

            case 3 -> {
                StringBuilder sb = new StringBuilder();
                for (room r : hospital.getRoomsList()) {
                    sb.append("Room: ").append(r.getRoomNumber())
                      .append(" | Type: ").append(r.getType())
                      .append(" | Available: ").append(r.isAvailable())
                      .append("\n----------------\n");
                }
                JOptionPane.showMessageDialog(null, sb.toString());
            }

            case 4 -> {
                int rid = Integer.parseInt(JOptionPane.showInputDialog("Room Number"));
                int pid = Integer.parseInt(JOptionPane.showInputDialog("Patient ID"));

                hospital.assignPatientToRoom(rid, pid);
                JOptionPane.showMessageDialog(null, "Patient Assigned to Room");
            }

            case 5 -> {
                int rid = Integer.parseInt(JOptionPane.showInputDialog("Room Number"));

                hospital.dischargeRoom(rid);
                JOptionPane.showMessageDialog(null, "Room Discharged Successfully");
            }
        }
    }

    // ================= MAIN =================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(HospitalGUI::new);
    }
}