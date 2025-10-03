import main.java.org.model.DoctorRegistration;
import main.java.org.model.PatientRegistration;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class test_hospital{
    @Test
    public void RegisterDoctor() {
        String actual = DoctorRegistration.registerDoctor("Tayo", "Surgeon", "08104883602");
        assertEquals("Doctor registered successfully", actual);
    }

    @Test
    public void displayDoctors() {
        String actual = DoctorRegistration.displayRegisteredDoctors("Tayo");
        assertEquals("Doctor Tayo is available",actual);
    }


    @Test
    public void isAvailable() {
        String actual = DoctorRegistration.isAvailble("Tayo");
        assertEquals("Doctor Tayo is available",actual);
    }

    //test for class patient registration
    @Test
    public void PatientRegistration() {
        String actual = PatientRegistration.registerPatient("Mrs Adekunle","35","08051170959","Pregnancy Delivery" );
        assertEquals("Doctor Tayo is available",actual);
    }

}