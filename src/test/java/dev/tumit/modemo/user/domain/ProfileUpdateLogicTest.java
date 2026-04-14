package dev.tumit.modemo.user.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProfileUpdateLogicTest {

    @Test
    void noChangeWhenNameAndEmailUnchanged() {
        User existing = new User("1", "John Doe", "john@example.com");
        ProfileUpdate newData = new ProfileUpdate("John Doe", "john@example.com");

        ProfileUpdateResult result = ProfileUpdateLogic.updateProfile(existing, newData);

        assertEquals(ProfileUpdateResult.NO_CHANGE, result);
    }

    @Test
    void updateDbWhenOnlyNameChanged() {
        User existing = new User("1", "John Doe", "john@example.com");
        ProfileUpdate newData = new ProfileUpdate("Jane Doe", "john@example.com");

        ProfileUpdateResult result = ProfileUpdateLogic.updateProfile(existing, newData);

        assertEquals(ProfileUpdateResult.UPDATE_DB, result);
    }

    @Test
    void updateDbAndSendEmailWhenOnlyEmailChanged() {
        User existing = new User("1", "John Doe", "john@example.com");
        ProfileUpdate newData = new ProfileUpdate("John Doe", "jane@example.com");

        ProfileUpdateResult result = ProfileUpdateLogic.updateProfile(existing, newData);

        assertEquals(ProfileUpdateResult.UPDATE_DB_AND_SEND_EMAIL, result);
    }

    @Test
    void updateDbAndSendEmailWhenBothChanged() {
        User existing = new User("1", "John Doe", "john@example.com");
        ProfileUpdate newData = new ProfileUpdate("Jane Doe", "jane@example.com");

        ProfileUpdateResult result = ProfileUpdateLogic.updateProfile(existing, newData);

        assertEquals(ProfileUpdateResult.UPDATE_DB_AND_SEND_EMAIL, result);
    }
}
