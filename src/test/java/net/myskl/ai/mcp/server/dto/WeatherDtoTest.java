package net.myskl.ai.mcp.server.dto;

import net.myskl.ai.mcp.server.dto.weather.daily.DailyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.hourly.HourlyWeatherDto;
import net.myskl.ai.mcp.server.dto.weather.threehourly.ThreeHourlyWeatherDto;
import net.myskl.ai.mcp.server.util.TestFixtures;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.json.JsonMapper;

public class WeatherDtoTest {

    private static final JsonMapper MAPPER = JsonMapper.builder().build();

    private static String HOURLY_WEATHER_DATA;
    private static String THREE_HOURLY_WEATHER_DATA;
    private static String DAILY_WEATHER_DATA;

    @BeforeAll
    static void loadFiles() {
        HOURLY_WEATHER_DATA = TestFixtures.readResource("/HourlyWeatherData.json");
        THREE_HOURLY_WEATHER_DATA = TestFixtures.readResource("/ThreeHourlyWeatherData.json");
        DAILY_WEATHER_DATA = TestFixtures.readResource("/DailyWeatherData.json");
    }

    @Test
    public void testParseHourly() {
        HourlyWeatherDto weatherDto = MAPPER.readValue(HOURLY_WEATHER_DATA, HourlyWeatherDto.class);
        Assertions.assertFalse(weatherDto.features().isEmpty());
        Assertions.assertEquals(49, weatherDto.features().getFirst().properties().timeSeries().size());
    }

    @Test
    public void testParseThreeHourly() {
        ThreeHourlyWeatherDto weatherDto = MAPPER.readValue(THREE_HOURLY_WEATHER_DATA, ThreeHourlyWeatherDto.class);
        Assertions.assertFalse(weatherDto.features().isEmpty());
        Assertions.assertEquals(57, weatherDto.features().getFirst().properties().timeSeries().size());
    }

    @Test
    public void testParseDaily() {
        DailyWeatherDto weatherDto = MAPPER.readValue(DAILY_WEATHER_DATA, DailyWeatherDto.class);
        Assertions.assertFalse(weatherDto.features().isEmpty());
        Assertions.assertEquals(8, weatherDto.features().getFirst().properties().timeSeries().size());
    }


}
