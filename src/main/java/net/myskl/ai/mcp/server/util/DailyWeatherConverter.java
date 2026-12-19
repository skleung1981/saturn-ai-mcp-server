package net.myskl.ai.mcp.server.util;

import net.myskl.ai.mcp.server.dto.weather.daily.DailyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.daily.SimplifiedDailyWeatherDto;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Objects;

public class DailyWeatherConverter implements WeatherConverter {

    private DailyWeatherConverter() {
        //Util Class
    }

    public static SimplifiedDailyWeatherDto convert(DailyWeatherDto dailyWeatherDto) {

        ZonedDateTime currentDatetime = ZonedDateTime.now(ZoneId.of(WeatherConverter.DEFAULT_TIME_ZONE));

        SimplifiedDailyWeatherDto dto;
        if (!Objects.isNull(dailyWeatherDto) && !Objects.isNull(dailyWeatherDto.features())
                && !dailyWeatherDto.features().isEmpty()) {
            List<SimplifiedDailyWeatherDto.SimplifiedDailyWeatherTimeSeries> dailyTimeSeries = dailyWeatherDto.features()
                    .getFirst().properties().timeSeries()
                    .stream()
                    .filter( timeSeries -> ZonedDateTime.parse(timeSeries.time()).isAfter(currentDatetime))
                    .map(timeSeries -> new SimplifiedDailyWeatherDto.SimplifiedDailyWeatherTimeSeries(
                            timeSeries.time(),
                            timeSeries.maxUvIndex(),
                            timeSeries.daySignificantWeatherCode(),
                            timeSeries.nightSignificantWeatherCode(),
                            timeSeries.dayMaxFeelsLikeTemp(),
                            timeSeries.nightMinFeelsLikeTemp(),
                            timeSeries.dayMaxScreenTemperature(),
                            timeSeries.nightMinScreenTemperature(),
                            timeSeries.dayProbabilityOfPrecipitation(),
                            timeSeries.nightProbabilityOfPrecipitation()
                    )).toList();
            dto = new SimplifiedDailyWeatherDto(dailyTimeSeries);
        } else {
            dto = new SimplifiedDailyWeatherDto(List.of());
        }
        return dto;
    }
}
