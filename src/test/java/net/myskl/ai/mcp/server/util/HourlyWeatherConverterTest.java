package net.myskl.ai.mcp.server.util;

import net.myskl.ai.mcp.server.dto.weather.hourly.HourlyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.hourly.SimplifiedHourlyWeatherDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

public class HourlyWeatherConverterTest {

    private static final JsonMapper MAPPER = JsonMapper.builder().build();
    private static String HOURLY_WEATHER_DATA;

    @BeforeAll
    static void loadFiles() {
        HOURLY_WEATHER_DATA = TestFixtures.readResource("/HourlyWeatherData.json");
    }

    @Test
    void testDailyWeatherConverter() {
        HourlyWeatherDto weatherDto = MAPPER.readValue(HOURLY_WEATHER_DATA, HourlyWeatherDto.class);
        SimplifiedHourlyWeatherDto target = HourlyWeatherConverter.convert(weatherDto);
        Assertions.assertNotNull(target);
        Assertions.assertNotNull(target.timeSeries());
    }
}
