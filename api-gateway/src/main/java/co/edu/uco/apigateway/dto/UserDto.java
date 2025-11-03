package co.edu.uco.apigateway.dto;

import java.util.UUID;

/**
 * Lightweight representation of a user returned in paginated responses.
 *
 * @param userId unique identifier of the user.
 * @param idType document type description.
 * @param idNumber document number.
 * @param fullName concatenated full name.
 * @param email email address.
 * @param mobileNumber mobile phone number.
 * @param emailConfirmed flag indicating whether the email has been confirmed.
 * @param mobileNumberConfirmed flag indicating whether the mobile number has been confirmed.
 */
public record UserDto(
        UUID userId,
        String idType,
        String idNumber,
        String fullName,
        String email,
        String mobileNumber,
        boolean emailConfirmed,
        boolean mobileNumberConfirmed) {
}
