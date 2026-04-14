package dev.tumit.modemo.user.infrastructure;

import dev.tumit.modemo.user.domain.User;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(String id);
    User save(User user);
}
