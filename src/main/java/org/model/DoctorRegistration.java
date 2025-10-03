package main.java.org.model;

import java.util.ArrayList;

import main.java.org.model.Exception.*;

public class DoctorRegistration {
    private String name;
    private String department;
    private String contact;

    static ArrayList<String> doctors = new ArrayList<String>();

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public static String registerDoctor(String name, String department, String contact) {

        Exception.registerDoctor(name, department, contact);

        doctors.add(name);
        doctors.add(department);
        doctors.add(contact);

        return "Doctor registered successfully";
    }

    public static String displayRegisteredDoctors(String tayo) {
        if(doctors.isEmpty()){
            return "No doctors available";
        }else{
            return doctors.toString();
        }

    }

    public static String isAvailble(String available){
        if (available.contains("Tayo")) {
            return "Doctor Tayo is available";
        }else{
            throw new IllegalArgumentException("Name not found");
        }

    }
}
