package user_management.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import user_management.api.UserCreated;
import user_management.dtos.requests.AddressDTO;
import user_management.dtos.requests.UserRequest;
import user_management.dtos.responses.UserResponse;
import user_management.models.Address;
import user_management.models.User;
import user_management.repositories.UserRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final ApplicationEventPublisher events;

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::userToUserResponse)
                .collect(Collectors.toList());
    }

    public Optional<UserResponse> getUserById(Long id) {
        return userRepository.findById(id)
                .map(this::userToUserResponse);
    }

    public boolean postUser(UserRequest requestBody) {
        if(userRepository.existsByEmail(requestBody.getEmail())){
            return false;
        }
        User user = new User();
        userResponseToUser(user, requestBody);
        User saved = userRepository.save(user);
        events.publishEvent(new UserCreated(saved.getId(), saved.getEmail()));
        return true;
    }

    public boolean putUserById(Long id, UserRequest requestBody) {
        return userRepository.findById(id)
                .map(existingUser -> {
                    userResponseToUser(existingUser, requestBody);
                    userRepository.save(existingUser);
                    return true;
                }).orElse(false);
    }

    public boolean deleteUserById(Long id) {
        return userRepository.findById(id)
                .map(existingUser -> {
                    userRepository.deleteById(id);
                    return true;
                }).orElse(false);
    }

    private UserResponse userToUserResponse(User user) {
        UserResponse userResponse = new UserResponse();
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPhone(user.getPhone());
        userResponse.setUserRole(user.getUserRole());

        if (user.getAddress() != null) {
            AddressDTO addressDTO = new AddressDTO();
            addressDTO.setCountry(user.getAddress().getCountry());
            addressDTO.setState(user.getAddress().getState());
            addressDTO.setStreet(user.getAddress().getStreet());
            addressDTO.setZipCode(user.getAddress().getZipCode());
            userResponse.setAddressDTO(addressDTO);
        }
        return userResponse;
    }

    private void userResponseToUser(User user, UserRequest userRequest) {
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());

        if (userRequest.getAddressDTO() != null) {
            Address address = new Address();
            address.setCountry(userRequest.getAddressDTO().getCountry());
            address.setState(userRequest.getAddressDTO().getState());
            address.setStreet(userRequest.getAddressDTO().getStreet());
            address.setZipCode(userRequest.getAddressDTO().getZipCode());
            user.setAddress(address);
        }
    }
}