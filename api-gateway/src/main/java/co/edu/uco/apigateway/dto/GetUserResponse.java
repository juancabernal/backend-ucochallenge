package co.edu.uco.apigateway.dto;

import java.util.UUID;

/**
 * Detailed user representation returned by the gateway when querying a user by identifier.
 *
 * @param userId user identifier.
 * @param idType document type identifier.
 * @param idNumber document number.
 * @param firstName first name.
 * @param secondName middle name.
 * @param firstSurname primary surname.
 * @param secondSurname secondary surname.
 * @param homeCity identifier of the home city.
 * @param email email address.
 * @param mobileNumber mobile phone number.
 * @param emailConfirmed {@code true} if the email has been confirmed.
 * @param mobileNumberConfirmed {@code true} if the mobile number has been confirmed.
 */
public record GetUserResponse(
        UUID userId,
        UUID idType,
        String idNumber,
        String firstName,
        String secondName,
        String firstSurname,
        String secondSurname,
        UUID homeCity,
        String email,
        String mobileNumber,
        boolean emailConfirmed,
        boolean mobileNumberConfirmed) {
}
