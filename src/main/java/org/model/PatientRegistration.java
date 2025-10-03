package main.java.org.model;

public class PatientRegistration {
    private String name;
    private int age;
    private int contact;
    private String reasonForVisit;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public int getContact() {
        return contact;
    }
    public void setContact(int contact) {
        this.contact = contact;
    }
    public String getReasonForVisit() {
        return reasonForVisit;
    }
    public void setReasonForVisit(String reasonForVisit) {
        this.reasonForVisit = reasonForVisit;
    }


    public static String registerPatient(String name, String age, String contact,String reasonForVisit) {
        if (!name.matches("[a-zA-Z]+")) throw new IllegalArgumentException("Input alpahabets Only");
        if (!age.matches("[0-9]+")) throw new IllegalArgumentException("Enter digits Only");
        if (!contact.matches("[0-9]+")) throw new IllegalArgumentException("Enter digits only");


    }

}
