package net.myskl.ai.mcp.server.util;

import net.myskl.ai.mcp.server.dto.weather.threehourly.SimplifiedThreeHourlyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.threehourly.SimplifiedThreeHourlyWeatherDto.*;
import net.myskl.ai.mcp.server.dto.weather.threehourly.ThreeHourlyWeatherDto;

import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Objects;

public class ThreeHourlyWeatherConverter implements WeatherConverter {

    private ThreeHourlyWeatherConverter() {
        //Util Class
    }

    public static SimplifiedThreeHourlyWeatherDto convert(ThreeHourlyWeatherDto threeHourlyWeatherDto) {

        ZonedDateTime currentDatetime = ZonedDateTime.now(ZoneId.of(WeatherConverter.DEFAULT_TIME_ZONE));

        SimplifiedThreeHourlyWeatherDto dto;
        if (!Objects.isNull(threeHourlyWeatherDto) && !Objects.isNull(threeHourlyWeatherDto.features())
                && !threeHourlyWeatherDto.features().isEmpty()) {
            List<SimplifiedThreeHourlyWeatherTimeSeries> dailyTimeSeries = threeHourlyWeatherDto.features()
                    .getFirst().properties().timeSeries()
                    .stream()
                    .filter( timeSeries -> ZonedDateTime.parse(timeSeries.time()).isAfter(currentDatetime))
                    .map(timeSeries -> new SimplifiedThreeHourlyWeatherTimeSeries(
                            timeSeries.time(),
                            timeSeries.maxScreenAirTemp(),
                            timeSeries.minScreenAirTemp(),
                            timeSeries.feelsLikeTemp(),
                            timeSeries.screenRelativeHumidity(),
                            timeSeries.uvIndex(),
                            timeSeries.significantWeatherCode(),
                            timeSeries.totalPrecipAmount(),
                            timeSeries.totalSnowAmount(),
                            timeSeries.probOfPrecipitation(),
                            timeSeries.probOfSnow(),
                            timeSeries.probOfRain()
                    )).toList();
            dto = new SimplifiedThreeHourlyWeatherDto(dailyTimeSeries);
        } else {
            dto = new SimplifiedThreeHourlyWeatherDto(List.of());
        }
        return dto;
    }
}
