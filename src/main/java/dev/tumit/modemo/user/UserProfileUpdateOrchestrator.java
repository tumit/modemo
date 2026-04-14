package dev.tumit.modemo.user;

import dev.tumit.modemo.user.domain.ProfileUpdate;
import dev.tumit.modemo.user.domain.ProfileUpdateLogic;
import dev.tumit.modemo.user.domain.ProfileUpdateResult;
import dev.tumit.modemo.user.domain.User;
import dev.tumit.modemo.user.infrastructure.EmailService;
import dev.tumit.modemo.user.infrastructure.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserProfileUpdateOrchestrator {

    private final UserRepository userRepository;
    private final EmailService emailService;

    public UserProfileUpdateOrchestrator(UserRepository userRepository, EmailService emailService) {
        this.userRepository = userRepository;
        this.emailService = emailService;
    }

    public void updateProfile(String userId, ProfileUpdate update) {
        User existing = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found: " + userId));

        ProfileUpdateResult result = ProfileUpdateLogic.updateProfile(existing, update);

        switch (result) {
            case NO_CHANGE:
                // do nothing
                break;
            case UPDATE_DB:
                userRepository.save(new User(existing.id(), update.name(), update.email()));
                break;
            case UPDATE_DB_AND_SEND_EMAIL:
                userRepository.save(new User(existing.id(), update.name(), update.email()));
                emailService.sendVerificationEmail(update.email());
                break;
        }
    }
}
