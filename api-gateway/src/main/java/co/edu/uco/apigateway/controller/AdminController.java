package co.edu.uco.apigateway.controller;

import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import co.edu.uco.apigateway.dto.ApiSuccessResponse;
import co.edu.uco.apigateway.dto.GetUserResponse;
import co.edu.uco.apigateway.dto.PageResponse;
import co.edu.uco.apigateway.dto.RegisterUserResponse;
import co.edu.uco.apigateway.dto.UserCreateRequest;
import co.edu.uco.apigateway.dto.UserDto;
import co.edu.uco.apigateway.proxy.UserServiceProxy;

/**
 * Administrative controller that exposes user-management operations through the gateway under the
 * {@code /api/admin/users} path. Every endpoint proxies the corresponding request to the
 * {@code UCOCHALLENGE} backend service while enforcing administrator privileges.
 */
@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserServiceProxy userServiceProxy;

    public AdminController(final UserServiceProxy userServiceProxy) {
        this.userServiceProxy = userServiceProxy;
    }

    /**
     * Registers a new user by delegating the request to the backend service.
     *
     * @param request payload describing the user to create.
     * @param authorization bearer token propagated to the backend.
     * @return backend confirmation response with the newly created user data.
     */
    @PostMapping("/users")
    @PreAuthorize("hasAuthority('administrador')")
    public ResponseEntity<ApiSuccessResponse<RegisterUserResponse>> createUser(
            @RequestBody @Valid final UserCreateRequest request,
            @RequestHeader(HttpHeaders.AUTHORIZATION) final String authorization) {
        final ApiSuccessResponse<RegisterUserResponse> response = userServiceProxy.createUser(request, authorization);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Retrieves the paginated list of users from the backend.
     *
     * @param queryParams pagination parameters received from the client.
     * @param authorization bearer token propagated to the backend.
     * @return paginated list of users wrapped inside {@link ApiSuccessResponse}.
     */
    @GetMapping("/users")
    @PreAuthorize("hasAuthority('administrador')")
    public ResponseEntity<ApiSuccessResponse<PageResponse<UserDto>>> getUsers(
            @RequestParam final Map<String, String> queryParams,
            @RequestHeader(HttpHeaders.AUTHORIZATION) final String authorization) {
        final ApiSuccessResponse<PageResponse<UserDto>> response = userServiceProxy.getAllUsers(queryParams, authorization);
        return ResponseEntity.ok(response);
    }

    /**
     * Obtains the detailed information of a user by its identifier.
     *
     * @param id unique identifier of the user.
     * @param authorization bearer token propagated to the backend.
     * @return backend response with the user detail.
     */
    @GetMapping("/users/{id}")
    @PreAuthorize("hasAuthority('administrador')")
    public ResponseEntity<ApiSuccessResponse<GetUserResponse>> getUserById(
            @PathVariable("id") final UUID id,
            @RequestHeader(HttpHeaders.AUTHORIZATION) final String authorization) {
        final ApiSuccessResponse<GetUserResponse> response = userServiceProxy.getUserById(id, authorization);
        return ResponseEntity.ok(response);
    }

    /**
     * Filters users based on the provided search criteria.
     *
     * @param filters filters received from the client.
     * @param authorization bearer token propagated to the backend.
     * @return paginated list of users matching the provided filters.
     */
    @GetMapping("/users/search")
    @PreAuthorize("hasAuthority('administrador')")
    public ResponseEntity<ApiSuccessResponse<PageResponse<UserDto>>> searchUsers(
            @RequestParam final Map<String, String> filters,
            @RequestHeader(HttpHeaders.AUTHORIZATION) final String authorization) {
        final ApiSuccessResponse<PageResponse<UserDto>> response = userServiceProxy.searchUsers(filters, authorization);
        return ResponseEntity.ok(response);
    }

    /**
     * Deletes a user by delegating the operation to the backend.
     *
     * @param id unique identifier of the user to delete.
     * @param authorization bearer token propagated to the backend.
     * @return backend confirmation response.
     */
    @DeleteMapping("/users/{id}")
    @PreAuthorize("hasAuthority('administrador')")
    public ResponseEntity<ApiSuccessResponse<Void>> deleteUser(
            @PathVariable("id") final UUID id,
            @RequestHeader(HttpHeaders.AUTHORIZATION) final String authorization) {
        final ApiSuccessResponse<Void> response = userServiceProxy.deleteUser(id, authorization);
        return ResponseEntity.ok(response);
    }
}
