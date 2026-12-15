package user_management.api;

import java.util.Optional;
import java.util.UUID;

public interface UserLookup {
    Optional<UserSummary> findByEmail(String email);
    Optional<UserSummary> findById(Long id);

}
