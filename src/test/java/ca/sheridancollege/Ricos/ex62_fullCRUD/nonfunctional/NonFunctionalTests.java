package ca.sheridancollege.Ricos.ex62_fullCRUD.nonfunctional;

import static org.junit.jupiter.api.Assertions.*;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.ui.ConcurrentModel;

import ca.sheridancollege.Ricos.ex62_fullCRUD.controllers.AppointmentController;


@SpringBootTest
public class NonFunctionalTests{

   @Autowired
    private AppointmentController controller;

    @Test
    public void testIndexPageLoadTime() {
        //Create a model to pass to the controller
        ConcurrentModel model = new ConcurrentModel();

        //Measure start time
        long startTime = System.currentTimeMillis();

        //Call the controller index method and record how long it takes to execute
        controller.index(model); //targeting the “first page load”

        //Measure end time
        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        //Assert that the page loads under 200ms
        assertTrue(duration < 200, "Index page should load under 200ms");
    }
}