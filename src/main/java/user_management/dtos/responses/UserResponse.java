package user_management.dtos.responses;

import lombok.Data;
import user_management.models.UserRole;
import user_management.dtos.requests.AddressDTO;

@Data
public class UserResponse {

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRole userRole;
    private AddressDTO addressDTO;
}