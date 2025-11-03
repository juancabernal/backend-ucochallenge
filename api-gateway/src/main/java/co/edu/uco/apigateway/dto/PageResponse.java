package co.edu.uco.apigateway.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Generic paginated response wrapper used by the gateway when reading list endpoints from the
 * UCO Challenge backend.
 *
 * @param items collection of items included in the current page.
 * @param pagination pagination metadata.
 * @param <T> type of the items contained in the page.
 */
public record PageResponse<T>(
        @JsonProperty("users") @JsonAlias({"items", "content"}) List<T> items,
        PaginationMetadata pagination) {
}
