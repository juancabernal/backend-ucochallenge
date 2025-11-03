package co.edu.uco.apigateway.proxy;

import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.util.UriBuilder;

import co.edu.uco.apigateway.dto.ApiSuccessResponse;
import co.edu.uco.apigateway.dto.GetUserResponse;
import co.edu.uco.apigateway.dto.PageResponse;
import co.edu.uco.apigateway.dto.RegisterUserResponse;
import co.edu.uco.apigateway.dto.UserCreateRequest;
import co.edu.uco.apigateway.dto.UserDto;

/**
 * Reactive client responsible for forwarding user-related operations to the
 * {@code UCOCHALLENGE} microservice through Eureka service discovery.
 *
 * <p><strong>Example usage</strong>
 * <pre>{@code
 * ApiSuccessResponse<RegisterUserResponse> created = userServiceProxy.createUser(request, "Bearer ey...");
 * ApiSuccessResponse<PageResponse<UserDto>> users = userServiceProxy.getAllUsers(Map.of("page", "0"), "Bearer ey...");
 * }</pre>
 */
@Service
public class UserServiceProxy {

    private static final String USERS_PATH = "/uco-challenge/api/v1/users";

    private final WebClient webClient;

    public UserServiceProxy(@Qualifier("ucoChallengeWebClient") final WebClient webClient) {
        this.webClient = webClient;
    }

    /**
     * Sends a request to create a new user in the UCO Challenge backend.
     *
     * @param user request payload to register a user.
     * @param authorizationHeader authorization token received from the client.
     * @return the backend response wrapped inside {@link ApiSuccessResponse}.
     */
    public ApiSuccessResponse<RegisterUserResponse> createUser(
            final UserCreateRequest user,
            final String authorizationHeader) {
        final WebClient.RequestBodySpec requestSpec = webClient.post().uri(USERS_PATH);
        applyAuthorization(requestSpec, authorizationHeader);
        return requestSpec
                .bodyValue(user)
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<ApiSuccessResponse<RegisterUserResponse>>() {
                })
                .block();
    }

    /**
     * Retrieves the paginated list of users from the backend applying the provided query parameters.
     *
     * @param queryParams map of query parameters (e.g., page, size).
     * @param authorizationHeader authorization token received from the client.
     * @return paginated list of users returned by the backend.
     */
    public ApiSuccessResponse<PageResponse<UserDto>> getAllUsers(
            final Map<String, String> queryParams,
            final String authorizationHeader) {
        final WebClient.RequestHeadersSpec<?> requestSpec = webClient
                .get()
                .uri(uriBuilder -> withQueryParams(uriBuilder.path(USERS_PATH), queryParams));
        applyAuthorization(requestSpec, authorizationHeader);
        return requestSpec
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<ApiSuccessResponse<PageResponse<UserDto>>>() {
                })
                .block();
    }

    /**
     * Obtains the detailed representation of a single user by its identifier.
     *
     * @param id unique identifier of the user.
     * @param authorizationHeader authorization token received from the client.
     * @return detailed user information.
     */
    public ApiSuccessResponse<GetUserResponse> getUserById(
            final UUID id,
            final String authorizationHeader) {
        final WebClient.RequestHeadersSpec<?> requestSpec = webClient
                .get()
                .uri(USERS_PATH + "/{id}", id);
        applyAuthorization(requestSpec, authorizationHeader);
        return requestSpec
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<ApiSuccessResponse<GetUserResponse>>() {
                })
                .block();
    }

    /**
     * Executes a filtered search of users using the provided criteria.
     *
     * @param filters query parameters representing filter criteria.
     * @param authorizationHeader authorization token received from the client.
     * @return paginated list of users that match the given filters.
     */
    public ApiSuccessResponse<PageResponse<UserDto>> searchUsers(
            final Map<String, String> filters,
            final String authorizationHeader) {
        final WebClient.RequestHeadersSpec<?> requestSpec = webClient
                .get()
                .uri(uriBuilder -> withQueryParams(uriBuilder.path(USERS_PATH + "/search"), filters));
        applyAuthorization(requestSpec, authorizationHeader);
        return requestSpec
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<ApiSuccessResponse<PageResponse<UserDto>>>() {
                })
                .block();
    }

    /**
     * Deletes a user by its identifier in the backend service.
     *
     * @param id identifier of the user to delete.
     * @param authorizationHeader authorization token received from the client.
     * @return backend confirmation response.
     */
    public ApiSuccessResponse<Void> deleteUser(
            final UUID id,
            final String authorizationHeader) {
        final WebClient.RequestHeadersSpec<?> requestSpec = webClient
                .delete()
                .uri(USERS_PATH + "/{id}", id);
        applyAuthorization(requestSpec, authorizationHeader);
        return requestSpec
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<ApiSuccessResponse<Void>>() {
                })
                .block();
    }

    private void applyAuthorization(final WebClient.RequestHeadersSpec<?> requestSpec, final String authorizationHeader) {
        if (StringUtils.hasText(authorizationHeader)) {
            requestSpec.headers(headers -> headers.set(HttpHeaders.AUTHORIZATION, authorizationHeader));
        }
    }

    private java.net.URI withQueryParams(final UriBuilder uriBuilder, final Map<String, String> queryParams) {
        if (!CollectionUtils.isEmpty(queryParams)) {
            queryParams.forEach((key, value) -> {
                if (StringUtils.hasText(value)) {
                    uriBuilder.queryParam(key, value);
                }
            });
        }
        return uriBuilder.build();
    }
}
