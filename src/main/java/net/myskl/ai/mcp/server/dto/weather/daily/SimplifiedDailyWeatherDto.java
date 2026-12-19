package net.myskl.ai.mcp.server.dto.weather.daily;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record SimplifiedDailyWeatherDto(List<SimplifiedDailyWeatherTimeSeries> timeSeries) {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record SimplifiedDailyWeatherTimeSeries(

            @JsonPropertyDescription("Forecast time. Format: ISO 8601")
            String time,
            @JsonPropertyDescription("Day Maximum UV Index")
            Integer maxUvIndex,
            @JsonPropertyDescription("Day Significant Weather Code")
            Integer daySignificantWeatherCode,
            @JsonPropertyDescription("Night Significant Weather Code")
            Integer nightSignificantWeatherCode,
            @JsonPropertyDescription("Day Maximum Feels Like Air Temperature. Unit: Celsius")
            Float dayMaxFeelsLikeTemp,
            @JsonPropertyDescription("Night Minimum Feels Like Air Temperature. Unit: Celsius")
            Float nightMinFeelsLikeTemp,
            @JsonPropertyDescription("Day Maximum Screen Air Temperature. Unit: Celsius")
            Float dayMaxScreenTemperature,
            @JsonPropertyDescription("Night Minimum Screen Air Temperature. Unit: Celsius")
            Float nightMinScreenTemperature,
            @JsonPropertyDescription("Probability of Precipitation During The Day. Unit: Percentage")
            Integer dayProbabilityOfPrecipitation,
            @JsonPropertyDescription("Probability of Precipitation During The Night. Unit: Percentage")
            Integer nightProbabilityOfPrecipitation
    ) {
    }
}
