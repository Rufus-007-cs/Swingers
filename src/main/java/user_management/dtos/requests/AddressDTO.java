package user_management.dtos.requests;

import lombok.Data;

@Data
public class AddressDTO {
    private String street;
    private String state;
    private String country;
    private String zipCode;

}
