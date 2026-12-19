package net.myskl.ai.mcp.server.util;

import net.myskl.ai.mcp.server.dto.weather.hourly.HourlyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.hourly.SimplifiedHourlyWeatherDto;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Objects;

public class HourlyWeatherConverter implements WeatherConverter {

    private HourlyWeatherConverter() {
        //Util Class
    }

    public static SimplifiedHourlyWeatherDto convert(HourlyWeatherDto hourlyWeatherDto) {

        ZonedDateTime currentDatetime = ZonedDateTime.now(ZoneId.of(WeatherConverter.DEFAULT_TIME_ZONE));

        SimplifiedHourlyWeatherDto dto;
        if (!Objects.isNull(hourlyWeatherDto) && !Objects.isNull(hourlyWeatherDto.features())
                && !hourlyWeatherDto.features().isEmpty()) {
            List<SimplifiedHourlyWeatherDto.SimplifiedHourlyWeatherTimeSeries> hourlyTimeSeries = hourlyWeatherDto.features()
                    .getFirst().properties().timeSeries()
                    .stream()
                    .filter( timeSeries -> ZonedDateTime.parse(timeSeries.time()).isAfter(currentDatetime))
                    .map(timeSeries -> new SimplifiedHourlyWeatherDto.SimplifiedHourlyWeatherTimeSeries(
                            timeSeries.time(),
                            timeSeries.screenTemperature(),
                            timeSeries.maxScreenAirTemp(),
                            timeSeries.minScreenAirTemp(),
                            timeSeries.screenDewPointTemperature(),
                            timeSeries.feelsLikeTemperature(),
                            timeSeries.screenRelativeHumidity(),
                            timeSeries.uvIndex(),
                            timeSeries.significantWeatherCode(),
                            timeSeries.precipitationRate(),
                            timeSeries.totalPrecipAmount(),
                            timeSeries.totalSnowAmount(),
                            timeSeries.probOfPrecipitation()
                    )).toList();
            dto = new SimplifiedHourlyWeatherDto(hourlyTimeSeries);
        } else {
            dto = new SimplifiedHourlyWeatherDto(List.of());
        }
        return dto;
    }
}
