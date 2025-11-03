package co.edu.uco.apigateway.dto;

import java.util.UUID;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request body used to register a new user through the gateway.
 * The fields mirror the structure defined by the {@code RegisterUserInputDTO}
 * in the UCO Challenge backend.
 *
 * @param idType identifier of the document type.
 * @param idNumber document number of the user.
 * @param firstName first name.
 * @param secondName middle name (optional).
 * @param firstSurname primary surname.
 * @param secondSurname secondary surname (optional).
 * @param homeCity identifier of the user's home city.
 * @param email email address.
 * @param mobileNumber contact mobile number.
 */
public record UserCreateRequest(
        @NotNull UUID idType,
        @NotBlank String idNumber,
        @NotBlank String firstName,
        String secondName,
        @NotBlank String firstSurname,
        String secondSurname,
        @NotNull UUID homeCity,
        @NotBlank @Email String email,
        @NotBlank String mobileNumber) {
}
