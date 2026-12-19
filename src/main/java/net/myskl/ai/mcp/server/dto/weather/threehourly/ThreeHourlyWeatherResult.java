package net.myskl.ai.mcp.server.dto.weather.threehourly;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ThreeHourlyWeatherResult(
        ThreeHourlyWeatherDto weather,
        String error,
        List<String> supportedCities) {

    public static ThreeHourlyWeatherResult ok(ThreeHourlyWeatherDto weather) {
        return new ThreeHourlyWeatherResult(weather, null, null);
    }

    public static ThreeHourlyWeatherResult unsupported(String city, List<String> cities) {
        return new ThreeHourlyWeatherResult(null,
                "City '" + city + "' is not supported. Use one of supportedCities.", cities);
    }
}