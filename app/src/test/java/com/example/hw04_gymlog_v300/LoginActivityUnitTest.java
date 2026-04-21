package com.example.hw04_gymlog_v300;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import com.example.hw04_gymlog_v300.database.entities.User;

import org.junit.Test;

public class LoginActivityUnitTest {

    @Test
    public void validLoginReturnsTrue() {
        User user = new User("admin1", "admin1");

        boolean result = LoginActivity.isValidLogin(user, "admin1");

        assertTrue(result);
    }

    @Test
    public void wrongPasswordReturnsFalse() {
        User user = new User("admin1", "admin1");

        boolean result = LoginActivity.isValidLogin(user, "wrongPassword");

        assertFalse(result);
    }

    @Test
    public void nullUserReturnsFalse() {
        boolean result = LoginActivity.isValidLogin(null, "admin1");

        assertFalse(result);
    }
}
