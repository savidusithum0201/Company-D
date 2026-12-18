package com.companyd.feedback.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StaffUserTest {

    @Test
    public void testLogin() {

        Dean dean = new Dean(
                "Demo Dean", "dean@example.com", "Test1234");

        assertTrue(dean.login("Test1234"));
        assertFalse(dean.login("WrongPassword"));
        assertFalse(dean.login(null));

        assertEquals("DEAN", dean.getRole());

        assertNotEquals("Test1234", dean.getPassword());
    }
}