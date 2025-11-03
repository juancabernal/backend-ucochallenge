package co.edu.uco.apigateway.dto;

/**
 * Generic success wrapper mirroring the format exposed by the UCO Challenge backend.
 *
 * @param userMessage message intended for end users.
 * @param data payload returned by the backend.
 * @param <T> type of the wrapped payload.
 */
public record ApiSuccessResponse<T>(String userMessage, T data) {

    /**
     * Creates a new {@link ApiSuccessResponse} instance.
     *
     * @param userMessage human readable message to display.
     * @param data payload returned by the backend.
     * @param <T> type of the wrapped payload.
     * @return a new success response.
     */
    public static <T> ApiSuccessResponse<T> of(final String userMessage, final T data) {
        return new ApiSuccessResponse<>(userMessage, data);
    }
}
