package net.myskl.ai.mcp.server.util;

import net.myskl.ai.mcp.server.dto.weather.hourly.HourlyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.hourly.SimplifiedHourlyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.threehourly.SimplifiedThreeHourlyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.threehourly.ThreeHourlyWeatherDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

public class ThreeHourlyWeatherConverterTest {

    private static final JsonMapper MAPPER = JsonMapper.builder().build();
    private static String THREE_HOURLY_WEATHER_DATA;

    @BeforeAll
    static void loadFiles() {
        THREE_HOURLY_WEATHER_DATA = TestFixtures.readResource("/ThreeHourlyWeatherData.json");
    }

    @Test
    void testDailyWeatherConverter() {
        ThreeHourlyWeatherDto weatherDto = MAPPER.readValue(THREE_HOURLY_WEATHER_DATA, ThreeHourlyWeatherDto.class);
        SimplifiedThreeHourlyWeatherDto target = ThreeHourlyWeatherConverter.convert(weatherDto);
        Assertions.assertNotNull(target);
        Assertions.assertNotNull(target.timeSeries());
    }
}
