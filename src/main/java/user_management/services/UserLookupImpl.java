package user_management.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import user_management.api.UserLookup;
import user_management.api.UserSummary;
import user_management.models.User;
import user_management.repositories.UserRepository;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
class UserLookupImpl implements UserLookup {

    private final UserRepository userRepository;

    @Override
    public Optional<UserSummary> findByEmail(String email) {
        return userRepository.findByEmail(email).map(this::toSummary);
    }

    @Override
    public Optional<UserSummary> findById(Long id) {
        return userRepository.findById(id).map(this::toSummary);
    }

    private UserSummary toSummary(User u) {
        return new UserSummary(u.getId(), u.getEmail(), u.getFirstName(), u.getLastName());
    }
}