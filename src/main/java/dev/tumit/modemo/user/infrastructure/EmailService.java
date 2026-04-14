package dev.tumit.modemo.user.infrastructure;

public interface EmailService {
    void sendVerificationEmail(String email);
}
