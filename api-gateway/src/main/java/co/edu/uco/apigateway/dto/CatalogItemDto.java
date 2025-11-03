package co.edu.uco.apigateway.dto;

import java.util.UUID;

/**
 * Represents a catalog entry returned by catalog endpoints.
 *
 * @param id unique identifier of the catalog item.
 * @param name human readable description of the catalog item.
 */
public record CatalogItemDto(UUID id, String name) {
}
