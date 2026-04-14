package dev.tumit.modemo.user.web;

import dev.tumit.modemo.user.UserProfileUpdateOrchestrator;
import dev.tumit.modemo.user.domain.ProfileUpdate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserProfileController {

    private final UserProfileUpdateOrchestrator orchestrator;

    public UserProfileController(UserProfileUpdateOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    @PutMapping("/{userId}/profile")
    public ResponseEntity<Void> updateProfile(@PathVariable String userId, @RequestBody ProfileUpdate update) {
        orchestrator.updateProfile(userId, update);
        return ResponseEntity.ok().build();
    }
}
