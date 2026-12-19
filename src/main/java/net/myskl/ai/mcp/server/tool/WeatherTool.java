package net.myskl.ai.mcp.server.tool;

import net.myskl.ai.mcp.server.config.WeatherConfiguration;
import net.myskl.ai.mcp.server.dto.location.Locations;
import net.myskl.ai.mcp.server.dto.weather.*;
import net.myskl.ai.mcp.server.dto.weather.daily.DailyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.daily.SimplifiedDailyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.daily.SimplifiedDailyWeatherResult;
import net.myskl.ai.mcp.server.dto.weather.hourly.HourlyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.hourly.HourlyWeatherResult;
import net.myskl.ai.mcp.server.dto.weather.hourly.SimplifiedHourlyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.hourly.SimplifiedHourlyWeatherResult;
import net.myskl.ai.mcp.server.dto.weather.threehourly.SimplifiedThreeHourlyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.threehourly.SimplifiedThreeHourlyWeatherResult;
import net.myskl.ai.mcp.server.dto.weather.threehourly.ThreeHourlyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.threehourly.ThreeHourlyWeatherResult;
import net.myskl.ai.mcp.server.service.LocationService;
import net.myskl.ai.mcp.server.util.DailyWeatherConverter;
import net.myskl.ai.mcp.server.util.HourlyWeatherConverter;
import net.myskl.ai.mcp.server.util.ThreeHourlyWeatherConverter;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Optional;

@Service
public class WeatherTool {

    private final WeatherConfiguration weatherConfiguration;
    private final RestClient restClient;
    private final LocationService locationService;

    public WeatherTool(WeatherConfiguration weatherConfiguration,
                       RestClient.Builder restClientBuilder,
                       LocationService locationService) {
        this.weatherConfiguration = weatherConfiguration;
        this.restClient = restClientBuilder.baseUrl(weatherConfiguration.weatherBaseUrl()).build();
        this.locationService = locationService;
    }

    @McpTool(description = """
            Get upcoming 48 hours weather information by city name, each hour per record.
            If it is not supported city, return the list of supported cities.
            """)
    public SimplifiedHourlyWeatherResult getHourlyWeather(
            @McpToolParam(description = """
                    UK city name, case-insensitive.
                    If the city is not supported, the result contains an error and the list of supported cities.
                    """, required = true) String cityName) {

        List<String> cities = List.copyOf(locationService.getLocations().keySet());

        Optional<String> matched = cities.stream()
                .filter(c -> c.equalsIgnoreCase(cityName))
                .findFirst();

        if (matched.isEmpty()) {
            return SimplifiedHourlyWeatherResult.unsupported(cityName, cities);
        }

        ResponseEntity<HourlyWeatherDto> weatherData = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(weatherConfiguration.weatherEndPoint())
                        .queryParam("location", matched.get())
                        .build(ForecastPeriod.HOURLY.getValue()))
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .toEntity(HourlyWeatherDto.class);

        SimplifiedHourlyWeatherDto dto = HourlyWeatherConverter.convert(weatherData.getBody());

        return SimplifiedHourlyWeatherResult.ok(dto);
    }

    @McpTool(description = """
            Get upcoming 7 days weather information by city name, three hour per record.
            If it is not supported city, return the list of supported cities.
            """)
    public SimplifiedThreeHourlyWeatherResult getThreeHourlyWeather(
            @McpToolParam(description = """
                    UK city name, case-insensitive.
                    If the city is not supported, the result contains an error and the list of supported cities.
                    """, required = true) String cityName) {

        List<String> cities = List.copyOf(locationService.getLocations().keySet());

        Optional<String> matched = cities.stream()
                .filter(c -> c.equalsIgnoreCase(cityName))
                .findFirst();

        if (matched.isEmpty()) {
            return SimplifiedThreeHourlyWeatherResult.unsupported(cityName, cities);
        }

        ResponseEntity<ThreeHourlyWeatherDto> weatherData = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(weatherConfiguration.weatherEndPoint())
                        .queryParam("location", matched.get())
                        .build(ForecastPeriod.THREE_HOURLY.getValue()))
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .toEntity(ThreeHourlyWeatherDto.class);

        SimplifiedThreeHourlyWeatherDto dto = ThreeHourlyWeatherConverter.convert(weatherData.getBody());

        return SimplifiedThreeHourlyWeatherResult.ok(dto);
    }

    @McpTool(description = """
            Get upcoming 7 days daily weather information by city name, every day per record.
            
            If it is not supported city, return the list of supported cities.
            """)
    public SimplifiedDailyWeatherResult getDailyWeather(
            @McpToolParam(description = """
                    UK city name, case-insensitive. 
                    If the city is not supported, the result contains an error and the list of supported cities.
                    """, required = true) String cityName) {

        List<String> cities = List.copyOf(locationService.getLocations().keySet());

        Optional<String> matched = cities.stream()
                .filter(c -> c.equalsIgnoreCase(cityName))
                .findFirst();

        if (matched.isEmpty()) {
            return SimplifiedDailyWeatherResult.unsupported(cityName, cities);
        }

        ResponseEntity<DailyWeatherDto> weatherData = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path(weatherConfiguration.weatherEndPoint())
                        .queryParam("location", matched.get())
                        .build(ForecastPeriod.DAILY.getValue()))
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .toEntity(DailyWeatherDto.class);

        SimplifiedDailyWeatherDto dto = DailyWeatherConverter.convert(weatherData.getBody());
        return SimplifiedDailyWeatherResult.ok(dto);
    }

    @McpTool(description = "Get supported city name")
    public Locations getSupportedCity() {
        return new Locations(this.locationService.getLocations());
    }
}
