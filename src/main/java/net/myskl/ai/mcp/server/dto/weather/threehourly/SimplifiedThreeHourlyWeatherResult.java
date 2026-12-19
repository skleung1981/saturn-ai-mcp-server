package net.myskl.ai.mcp.server.dto.weather.threehourly;


import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record SimplifiedThreeHourlyWeatherResult(
        ZonedDateTime currentDatetime,
        SimplifiedThreeHourlyWeatherDto weather,
        String error,
        List<String> supportedCities) {

    public static SimplifiedThreeHourlyWeatherResult ok(SimplifiedThreeHourlyWeatherDto weather) {
        return new SimplifiedThreeHourlyWeatherResult(ZonedDateTime.now(ZoneId.of("Europe/London")),
                weather, null, null);
    }

    public static SimplifiedThreeHourlyWeatherResult unsupported(String city, List<String> cities) {
        return new SimplifiedThreeHourlyWeatherResult(ZonedDateTime.now(ZoneId.of("Europe/London")),
                null, "City '" + city + "' is not supported. Use one of supportedCities.", cities);
    }
}
