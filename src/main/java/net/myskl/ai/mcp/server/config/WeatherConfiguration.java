package net.myskl.ai.mcp.server.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "tool.weather-service")
public record WeatherConfiguration (String weatherBaseUrl,
                                    String locationEndpoint,
                                    String weatherEndPoint) {
}
