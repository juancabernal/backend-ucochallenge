package co.edu.uco.apigateway.dto;

import java.util.UUID;

/**
 * Response returned after creating a new user.
 *
 * @param userId identifier of the created user.
 * @param fullName full name concatenation.
 * @param email email address of the created user.
 */
public record RegisterUserResponse(UUID userId, String fullName, String email) {
}
