package net.myskl.ai.mcp.server.dto.weather.threehourly;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record SimplifiedThreeHourlyWeatherDto(List<SimplifiedThreeHourlyWeatherTimeSeries> timeSeries) {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record SimplifiedThreeHourlyWeatherTimeSeries(
            @JsonPropertyDescription("Forecast time. Format: ISO 8601")
            String time,
            @JsonPropertyDescription("Maximum Screen Air Temperature Over Previous Three Hours. Unit: Celsius")
            Float maxScreenAirTemp,
            @JsonPropertyDescription("Minimum Screen Air Temperature Over Previous Three Hours. Unit: Celsius")
            Float minScreenAirTemp,
            @JsonPropertyDescription("Feels Like Temperature Over Previous Three Hours. Unit: Celsius")
            Float feelsLikeTemp,
            @JsonPropertyDescription("Screen Relative Humidity Over Previous Three Hours. Unit: Percentage")
            Float screenRelativeHumidity,
            @JsonPropertyDescription("Maximum UV Index Over Previous Three Hours")
            Integer uvIndex,
            @JsonPropertyDescription("Three Hour Significant Weather Code")
            Integer significantWeatherCode,
            @JsonPropertyDescription("Total Precipitation Amount Over Previous Three Hours. Unit: Millimetres")
            Float totalPrecipAmount,
            @JsonPropertyDescription("Total Snow Amount Over Previous Three Hours. Unit: Millimetres")
            Float totalSnowAmount,
            @JsonPropertyDescription("Three Hour Probability of Precipitation. Unit: Percentage")
            Integer probOfPrecipitation,
            @JsonPropertyDescription("Three Hour Probability of Snow. Unit: Percentage")
            Integer probOfSnow,
            @JsonPropertyDescription("Three Hour Probability of Rain. Unit: Percentage")
            Integer probOfRain
    ) {
    }
}
