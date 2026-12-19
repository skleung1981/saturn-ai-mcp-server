package net.myskl.ai.mcp.server.util;

import net.myskl.ai.mcp.server.dto.weather.daily.DailyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.daily.SimplifiedDailyWeatherDto;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

public class DailyWeatherConverterTest {

    private static final JsonMapper MAPPER = JsonMapper.builder().build();
    private static String DAILY_WEATHER_DATA;

    @BeforeAll
    static void loadFiles() {
        DAILY_WEATHER_DATA = TestFixtures.readResource("/DailyWeatherData.json");
    }

    @Test
    void testDailyWeatherConverter() {
        DailyWeatherDto weatherDto = MAPPER.readValue(DAILY_WEATHER_DATA, DailyWeatherDto.class);
        SimplifiedDailyWeatherDto target = DailyWeatherConverter.convert(weatherDto);
        Assertions.assertNotNull(target);
        Assertions.assertNotNull(target.timeSeries());
    }
}
