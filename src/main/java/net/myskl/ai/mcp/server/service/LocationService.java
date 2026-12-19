package net.myskl.ai.mcp.server.service;

import net.myskl.ai.mcp.server.config.WeatherConfiguration;
import net.myskl.ai.mcp.server.dto.location.Location;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class LocationService {

    private final RestClient restClient;
    private final WeatherConfiguration config;

    public LocationService(WeatherConfiguration config, RestClient.Builder builder) {
        this.config = config;
        this.restClient = builder.baseUrl(config.weatherBaseUrl()).build();
    }

    @Cacheable("supported-cities")
    public Map<String, Location> getLocations() {
        return restClient.get()
                .uri(b -> b.path(config.locationEndpoint()).build())
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .body(new ParameterizedTypeReference<Map<String, Location>>() {});
    }
}
