package co.edu.uco.apigateway.proxy;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.reactive.function.client.WebClient;

import co.edu.uco.apigateway.dto.ApiSuccessResponse;
import co.edu.uco.apigateway.dto.CatalogItemDto;

/**
 * Proxy responsible for exposing catalog lookups through the API Gateway.
 *
 * <p><strong>Example usage</strong>
 * <pre>{@code
 * ApiSuccessResponse<List<CatalogItemDto>> idTypes = catalogServiceProxy.getIdTypes("Bearer ey...");
 * ApiSuccessResponse<List<CatalogItemDto>> cities = catalogServiceProxy.getCities("Bearer ey...");
 * }</pre>
 */
@Service
public class CatalogServiceProxy {

    private static final String ID_TYPES_PATH = "/uco-challenge/api/v1/catalogs/id-types";
    private static final String CITIES_PATH = "/uco-challenge/api/v1/catalogs/cities";

    private final WebClient webClient;

    public CatalogServiceProxy(@Qualifier("ucoChallengeWebClient") final WebClient webClient) {
        this.webClient = webClient;
    }

    /**
     * Retrieves the catalog of identification document types from the backend.
     *
     * @param authorizationHeader authorization token received from the client.
     * @return catalog entries for identification document types.
     */
    public ApiSuccessResponse<List<CatalogItemDto>> getIdTypes(final String authorizationHeader) {
        final WebClient.RequestHeadersSpec<?> requestSpec = webClient.get().uri(ID_TYPES_PATH);
        applyAuthorization(requestSpec, authorizationHeader);
        return requestSpec
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<ApiSuccessResponse<List<CatalogItemDto>>>() {
                })
                .block();
    }

    /**
     * Retrieves the catalog of cities from the backend service.
     *
     * @param authorizationHeader authorization token received from the client.
     * @return catalog entries describing cities.
     */
    public ApiSuccessResponse<List<CatalogItemDto>> getCities(final String authorizationHeader) {
        final WebClient.RequestHeadersSpec<?> requestSpec = webClient.get().uri(CITIES_PATH);
        applyAuthorization(requestSpec, authorizationHeader);
        return requestSpec
                .retrieve()
                .bodyToMono(new ParameterizedTypeReference<ApiSuccessResponse<List<CatalogItemDto>>>() {
                })
                .block();
    }

    private void applyAuthorization(final WebClient.RequestHeadersSpec<?> requestSpec, final String authorizationHeader) {
        if (StringUtils.hasText(authorizationHeader)) {
            requestSpec.headers(headers -> headers.set(HttpHeaders.AUTHORIZATION, authorizationHeader));
        }
    }
}
