package dev.tumit.modemo.user;

import dev.tumit.modemo.user.domain.ProfileUpdate;
import dev.tumit.modemo.user.domain.User;
import dev.tumit.modemo.user.infrastructure.EmailService;
import dev.tumit.modemo.user.infrastructure.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserProfileUpdateOrchestratorTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private EmailService emailService;

    private UserProfileUpdateOrchestrator orchestrator;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        orchestrator = new UserProfileUpdateOrchestrator(userRepository, emailService);
    }

    @Test
    void noChangeWhenNoUpdates() {
        User existing = new User("1", "John Doe", "john@example.com");
        ProfileUpdate update = new ProfileUpdate("John Doe", "john@example.com");

        when(userRepository.findById("1")).thenReturn(Optional.of(existing));

        orchestrator.updateProfile("1", update);

        verify(userRepository, never()).save(any());
        verify(emailService, never()).sendVerificationEmail(any());
    }

    @Test
    void updateDbWhenOnlyNameChanged() {
        User existing = new User("1", "John Doe", "john@example.com");
        ProfileUpdate update = new ProfileUpdate("Jane Doe", "john@example.com");
        User updated = new User("1", "Jane Doe", "john@example.com");

        when(userRepository.findById("1")).thenReturn(Optional.of(existing));

        orchestrator.updateProfile("1", update);

        verify(userRepository).save(updated);
        verify(emailService, never()).sendVerificationEmail(any());
    }

    @Test
    void updateDbAndSendEmailWhenEmailChanged() {
        User existing = new User("1", "John Doe", "john@example.com");
        ProfileUpdate update = new ProfileUpdate("John Doe", "jane@example.com");
        User updated = new User("1", "John Doe", "jane@example.com");

        when(userRepository.findById("1")).thenReturn(Optional.of(existing));

        orchestrator.updateProfile("1", update);

        verify(userRepository).save(updated);
        verify(emailService).sendVerificationEmail("jane@example.com");
    }

    @Test
    void updateDbAndSendEmailWhenBothChanged() {
        User existing = new User("1", "John Doe", "john@example.com");
        ProfileUpdate update = new ProfileUpdate("Jane Doe", "jane@example.com");
        User updated = new User("1", "Jane Doe", "jane@example.com");

        when(userRepository.findById("1")).thenReturn(Optional.of(existing));

        orchestrator.updateProfile("1", update);

        verify(userRepository).save(updated);
        verify(emailService).sendVerificationEmail("jane@example.com");
    }

    @Test
    void throwsExceptionWhenUserNotFound() {
        when(userRepository.findById("1")).thenReturn(Optional.empty());

        ProfileUpdate update = new ProfileUpdate("John Doe", "john@example.com");

        RuntimeException exception = assertThrows(RuntimeException.class, () -> orchestrator.updateProfile("1", update));
        assertEquals("User not found: 1", exception.getMessage());
    }
}
