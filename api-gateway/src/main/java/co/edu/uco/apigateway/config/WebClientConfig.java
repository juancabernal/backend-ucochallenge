package co.edu.uco.apigateway.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configures load-balanced {@link WebClient} instances to communicate with the registered
 * microservices through Eureka.
 */
@Configuration
public class WebClientConfig {

    /**
     * Provides a load-balanced {@link WebClient.Builder} that uses the Spring Cloud LoadBalancer
     * infrastructure to resolve service instances registered in Eureka.
     *
     * @return load-balanced {@link WebClient.Builder}.
     */
    @Bean
    @LoadBalanced
    public WebClient.Builder loadBalancedWebClientBuilder() {
        return WebClient.builder();
    }

    /**
     * Creates a {@link WebClient} instance pre-configured with the base URL for the
     * {@code UCOCHALLENGE} service.
     *
     * @param builder load-balanced builder injected by Spring.
     * @return configured {@link WebClient} targeting the UCO Challenge backend.
     */
    @Bean
    public WebClient ucoChallengeWebClient(final WebClient.Builder builder) {
        return builder.baseUrl("lb://UCOCHALLENGE").build();
    }
}
