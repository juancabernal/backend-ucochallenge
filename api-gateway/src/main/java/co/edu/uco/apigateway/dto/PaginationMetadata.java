package co.edu.uco.apigateway.dto;

/**
 * Metadata describing pagination information returned by list/search endpoints.
 *
 * @param page current page number (zero-based).
 * @param size number of elements per page.
 * @param totalElements total number of elements available.
 * @param totalPages total number of pages available.
 * @param hasNext {@code true} if there is a subsequent page.
 * @param hasPrevious {@code true} if there is a previous page.
 */
public record PaginationMetadata(
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean hasNext,
        boolean hasPrevious) {
}
