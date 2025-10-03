package main.java.org.model;

public class Exception {

    public static String registerDoctor(String name, String department, String contact) {
        if (!name.matches("[a-zA-Z]+")) throw new IllegalArgumentException("Input alpahabets Only");
        if (!department.matches("[a-zA-Z]+")) throw new IllegalArgumentException("Enter alpahabets Only");
        if (!contact.matches("[0-9]+")) throw new IllegalArgumentException("Enter digits only");

        return  ""; // am not return anything because the method is valid
    }
}
