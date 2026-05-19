/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalsystem;

import java.util.ArrayList;

public class Hospitalsys {

    private ArrayList<Patient> patients;
    private ArrayList<Doctor> doctors;
    private ArrayList<Nurse> nurses;
    private ArrayList<Department> departments;
    private ArrayList<Appointment> appointments;
    private ArrayList<room> rooms;

    public Hospitalsys() {
        patients = new ArrayList<>();
        doctors = new ArrayList<>();
        nurses = new ArrayList<>();
        departments = new ArrayList<>();
        appointments = new ArrayList<>();
        rooms = new ArrayList<>();
    }

    // ================= PATIENT =================
    public void addPatient(Patient p) { patients.add(p); }

    public void removePatient(int id) {
        patients.removeIf(p -> p.getId() == id);
    }

    public Patient searchPatient(int id) {
        for (Patient p : patients)
            if (p.getId() == id) return p;
        return null;
    }

    public ArrayList<Patient> getPatientsList() { return patients; }

    public void displayAllPatients() {
        for (Patient p : patients) {
            System.out.println("----------------");
            p.displayinfo();
        }
    }

    // ================= DOCTOR =================
    public void addDoctor(Doctor d) { doctors.add(d); }

    public void removeDoctor(int id) {
        doctors.removeIf(d -> d.getId() == id);
    }

    public Doctor searchDoctor(int id) {
        for (Doctor d : doctors)
            if (d.getId() == id) return d;
        return null;
    }

    public ArrayList<Doctor> getDoctorsList() { return doctors; }

    public void displayAllDoctors() {
        for (Doctor d : doctors) {
            System.out.println("----------------");
            d.displayinfo();
        }
    }

    // ================= NURSE =================
    public void addNurse(Nurse n) { nurses.add(n); }

    public void removeNurse(int id) {
        nurses.removeIf(n -> n.getId() == id);
    }

    public Nurse searchNurse(int id) {
        for (Nurse n : nurses)
            if (n.getId() == id) return n;
        return null;
    }

    public ArrayList<Nurse> getNursesList() { return nurses; }

    public void displayAllNurses() {
        for (Nurse n : nurses) {
            System.out.println("----------------");
            n.displayinfo();
        }
    }

    // ================= DEPARTMENT =================
    public void addDepartment(Department d) {
        departments.add(d);
    }

    public ArrayList<Department> getDepartmentsList() {
        return departments;
    }

    public void displayAllDepartments() {
        for (Department d : departments) {
            System.out.println("----------------");
            System.out.println("Department: " + d.getDepartmentName());
        }
    }

    // ================= APPOINTMENT =================
    public void createAppointment(Appointment a) {
        appointments.add(a);
    }

    public ArrayList<Appointment> getAppointmentsList() {
        return appointments;
    }

    public void displayAllAppointments() {
        for (Appointment a : appointments) {
            System.out.println("----------------");
            a.displayAppointment();
        }
    }

    // ================= ROOM =================
    public void addRoom(room r) { rooms.add(r); }

    public void removeRoom(int roomNumber) {
        rooms.removeIf(r -> r.getRoomNumber() == roomNumber);
    }

    public room searchRoom(int roomNumber) {
        for (room r : rooms)
            if (r.getRoomNumber() == roomNumber)
                return r;
        return null;
    }

    public ArrayList<room> getRoomsList() { return rooms; }

    public void displayAllRooms() {
        for (room r : rooms) {
            System.out.println("----------------");
            r.displayRoom();
        }
    }

    public void assignPatientToRoom(int roomNumber, int patientId) {
        room r = searchRoom(roomNumber);
        Patient p = searchPatient(patientId);

        if (r != null && p != null) {
            r.assignPatient(p);
        }
    }

    public void dischargeRoom(int roomNumber) {
        room r = searchRoom(roomNumber);
        if (r != null) {
            r.dischargePatient();
        }
    }
}