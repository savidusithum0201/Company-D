package com.companyd.feedback.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StaffUserTest {

    @Test
    public void testLogin() {

        Dean dean = new Dean(
                "D001", "Demo Dean",
                "dean@example.com", "Test1234");

        assertTrue(dean.login("Test1234"));
        assertFalse(dean.login("WrongPassword"));

        assertTrue(dean.login("Test1234"));
        assertFalse(dean.login(null));

        assertEquals("DEAN", dean.getRole());
    }
}