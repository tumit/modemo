package dev.tumit.modemo.user.domain;

public class ProfileUpdateLogic {

    public static ProfileUpdateResult updateProfile(User existing, ProfileUpdate newData) {
        boolean nameChanged = !newData.name().equals(existing.name());
        boolean emailChanged = !newData.email().equals(existing.email());

        if (!nameChanged && !emailChanged) {
            return ProfileUpdateResult.NO_CHANGE;
        } else if (emailChanged) {
            return ProfileUpdateResult.UPDATE_DB_AND_SEND_EMAIL;
        } else {
            return ProfileUpdateResult.UPDATE_DB;
        }
    }
}
