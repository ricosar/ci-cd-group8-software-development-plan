package ca.sheridancollege.Ricos.ex62_fullCRUD.functional;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.ui.ExtendedModelMap;

import ca.sheridancollege.Ricos.ex62_fullCRUD.beans.Appointment;
import ca.sheridancollege.Ricos.ex62_fullCRUD.controllers.AppointmentController;
import ca.sheridancollege.Ricos.ex62_fullCRUD.database.DatabaseAccess;


@SpringBootTest
public class FunctionalTests{

    @Autowired
    private AppointmentController controller;

    @Autowired
	private DatabaseAccess da;

    @Test
    public void testValidAppointmentCreation() {

        Appointment appointment = new Appointment();
        appointment.setEmail("test@example.com");
        appointment.setFirstName("Test User");
        appointment.setAppointmentDate(LocalDate.now().plusDays(1)); //2025-12-01

        appointment.setAppointmentTime(LocalTime.of(10, 0)); //10:00am

        ///Spring normally provides a Model during real HTTP requests, so in tests we create one manually.
        ExtendedModelMap model = new ExtendedModelMap(); //Spring normally provides this automatically
        
        //Calling insertAppointment method in the AppointmentController class to insert the appointment.
        controller.insertAppointment(model, appointment);

        var list = da.getAllAppointments();
        Appointment last = list.get(list.size() - 1); //get last row

        assertEquals("test@example.com", last.getEmail());
        assertEquals("Test User", last.getFirstName());
    }



    @Test
    public void testEdgeCaseEmailMaxLength() {
        //Email at max length from edge_cases.json
        Appointment appointment = new Appointment();
        appointment.setEmail("verylongemailaddressthatisatthemaximumlength@example.com");
        appointment.setFirstName("Max Email User");
        appointment.setAppointmentDate(LocalDate.now().plusDays(1));  //Set appointment for tomorrow
        appointment.setAppointmentTime(LocalTime.of(10, 0)); // Set appointment at 10:00am

            ///Spring normally provides a Model during real HTTP requests, so in tests we create one manually.
        ExtendedModelMap model = new ExtendedModelMap(); //Spring normally provides this automatically
        
        //Calling insertAppointment method in the AppointmentController class to insert the appointment.
        controller.insertAppointment(model, appointment);

        var list = da.getAllAppointments();
        Appointment last = list.get(list.size() - 1); //get last row

        assertEquals("verylongemailaddressthatisatthemaximumlength@example.com", last.getEmail());

        assertEquals("Max Email User",last.getFirstName());

    }


}
