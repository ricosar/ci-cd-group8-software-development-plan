package ca.sheridancollege.Ricos.ex62_fullCRUD.smoke;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.ui.ExtendedModelMap;


import ca.sheridancollege.Ricos.ex62_fullCRUD.beans.Appointment;
import ca.sheridancollege.Ricos.ex62_fullCRUD.controllers.AppointmentController;
import ca.sheridancollege.Ricos.ex62_fullCRUD.database.DatabaseAccess;

@SpringBootTest
public class SmokeTests{

    @Autowired
    private AppointmentController controller;

    @Autowired
    private DatabaseAccess da;


    @Test
    public void smokeTest_invalidAppointmentDoesNotExist() {
        //Create an invalid appointment (e.g., missing email)
        Appointment appointment = new Appointment();
        appointment.setFirstName("No Email User");
        appointment.setAppointmentDate(LocalDate.of(2025, 12, 3));
        appointment.setAppointmentTime(LocalTime.of(9, 0));

        //Do NOT insert it into the database

        //Try to retrieve it by ID (which is null or nonexistent)
        List<Appointment> results = da.getAppointmentListById(appointment.getAppointmentId());

        //Smoke test: assert that it does NOT exist
        assertFalse(results.size() > 0, "Appointment with missing email should not exist in the database");
    }


        @Test
        public void smokeTest_invalidAppointmentDoesNotCrash() {

            Appointment appointment = new Appointment();
            appointment.setFirstName("No Email User");
            appointment.setAppointmentDate(LocalDate.of(2025, 12, 3));
            appointment.setAppointmentTime(LocalTime.of(9, 0));

            ExtendedModelMap model = new ExtendedModelMap();

            //A smoke test simply checks the endpoint doesn't crash
            assertDoesNotThrow(() -> controller.insertAppointment(model, appointment)); //is a lambda representing the code to execute.
        }

}
