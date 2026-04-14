package dev.tumit.modemo.user.infrastructure;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class FakeEmailService implements EmailService {

    private static final Logger logger = LoggerFactory.getLogger(FakeEmailService.class);

    @Override
    public void sendVerificationEmail(String email) {
        logger.info("Fake email service: Sending verification email to {}", email);
    }
}

