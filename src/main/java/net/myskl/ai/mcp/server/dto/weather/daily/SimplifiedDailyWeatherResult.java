package net.myskl.ai.mcp.server.dto.weather.daily;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record SimplifiedDailyWeatherResult(
        ZonedDateTime currentDatetime,
        SimplifiedDailyWeatherDto weather,
        String error,
        List<String> supportedCities
) {


    public static SimplifiedDailyWeatherResult ok(SimplifiedDailyWeatherDto weather) {
        return new SimplifiedDailyWeatherResult(ZonedDateTime.now(ZoneId.of("Europe/London")),
                weather, null, null);
    }

    public static SimplifiedDailyWeatherResult unsupported(String city, List<String> cities) {
        return new SimplifiedDailyWeatherResult(ZonedDateTime.now(ZoneId.of("Europe/London")),
                null, "City '" + city + "' is not supported. Use one of supportedCities.", cities);
    }
}
