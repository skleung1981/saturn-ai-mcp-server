package net.myskl.ai.mcp.server.dto.weather.hourly;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record SimplifiedHourlyWeatherDto(List<SimplifiedHourlyWeatherTimeSeries> timeSeries) {

    public record SimplifiedHourlyWeatherTimeSeries(
            @JsonPropertyDescription("Forecast time. Format: ISO 8601")
            String time,
            @JsonPropertyDescription("Screen Air Temperature. Unit: Celsius")
            Float screenTemperature,
            @JsonPropertyDescription("Maximum Screen Air Temperature Over Previous Hour. Unit: Celsius")
            Float maxScreenAirTemp,
            @JsonPropertyDescription("Minimum Screen Air Temperature Over Previous Hour. Unit: Celsius")
            Float minScreenAirTemp,
            @JsonPropertyDescription("Screen Dew Point Temperature. Unit: Celsius")
            Float screenDewPointTemperature,
            @JsonPropertyDescription("Feels Like Temperature. Unit: Celsius")
            Float feelsLikeTemperature,
            @JsonPropertyDescription("Screen Relative Humidity. Unit: Percentage")
            Float screenRelativeHumidity,
            @JsonPropertyDescription("UV Index")
            Integer uvIndex,
            @JsonPropertyDescription("Significant Weather Code")
            Integer significantWeatherCode,
            @JsonPropertyDescription("Precipitation Rate. Unit: Millimetres per hour")
            Float precipitationRate,
            @JsonPropertyDescription("Total Precipitation Amount Over Previous Hour. Unit: Millimetres")
            Float totalPrecipAmount,
            @JsonPropertyDescription("Total Snow Amount Over Previous Hour. Unit: Millimetres")
            Float totalSnowAmount,
            @JsonPropertyDescription("Probability of Precipitation. Unit: Percentage")
            Integer probOfPrecipitation
    ) {
    }
}
