package net.myskl.ai.mcp.server.dto.weather.hourly;


import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record SimplifiedHourlyWeatherResult(
        ZonedDateTime currentDatetime,
        SimplifiedHourlyWeatherDto weather,
        String error,
        List<String> supportedCities
) {

    public static SimplifiedHourlyWeatherResult ok(SimplifiedHourlyWeatherDto weather) {
        return new SimplifiedHourlyWeatherResult(ZonedDateTime.now(ZoneId.of("Europe/London")),
                weather, null, null);
    }

    public static SimplifiedHourlyWeatherResult unsupported(String city, List<String> cities) {
        return new SimplifiedHourlyWeatherResult(ZonedDateTime.now(ZoneId.of("Europe/London")),
                null, "City '" + city + "' is not supported. Use one of supportedCities.", cities);
    }
}
