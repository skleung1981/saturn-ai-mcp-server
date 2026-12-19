package net.myskl.ai.mcp.server.dto.weather.daily;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record DailyWeatherDto(String type, List<DailyWeatherFeature> features) {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record DailyWeatherFeature(String type, DailyWeatherFeatureProperties properties) {
        @JsonInclude(JsonInclude.Include.NON_NULL)
        public record DailyWeatherFeatureProperties(List<DailyWeatherTimeSeries> timeSeries) {
        }

        @JsonInclude(JsonInclude.Include.NON_NULL)
        public record DailyWeatherTimeSeries(
                @JsonPropertyDescription("Forecast time. Format: ISO 8601")
                String time,
                @JsonPropertyDescription("10m Wind Speed at Local Midday. Unit: Metres per second")
                Float midday10MWindSpeed,
                @JsonPropertyDescription("10m Wind Speed at Local Midnight. Unit: Metres per second")
                Float midnight10MWindSpeed,
                @JsonPropertyDescription("10m Wind Direction at Local Midday. Unit: Degrees")
                Integer midday10MWindDirection,
                @JsonPropertyDescription("10m Wind Direction at Local Midnight. Unit: Degrees")
                Integer midnight10MWindDirection,
                @JsonPropertyDescription("10m Wind Gust Speed at Local Midday. Unit: Metres per second")
                Float midday10MWindGust,
                @JsonPropertyDescription("10m Wind Gust Speed at Local Midnight. Unit: Metres per second")
                Float midnight10MWindGust,
                @JsonPropertyDescription("Visibility at Local Midday. Unit: Metres")
                Integer middayVisibility,
                @JsonPropertyDescription("Visibility at Local Midnight. Unit: Metres")
                Integer midnightVisibility,
                @JsonPropertyDescription("Relative Humidity at Local Midday. Unit: Percentage")
                Float middayRelativeHumidity,
                @JsonPropertyDescription("Relative Humidity at Local Midnight. Unit: Percentage")
                Float midnightRelativeHumidity,
                @JsonPropertyDescription("Mean Sea Level Pressure at Local Midday. Unit: Pascals")
                Integer middayMslp,
                @JsonPropertyDescription("Mean Sea Level Pressure at Local Midnight. Unit: Pascals")
                Integer midnightMslp,
                @JsonPropertyDescription("Day Maximum UV Index")
                Integer maxUvIndex,
                @JsonPropertyDescription("Day Significant Weather Code")
                Integer daySignificantWeatherCode,
                @JsonPropertyDescription("Night Significant Weather Code")
                Integer nightSignificantWeatherCode,
                @JsonPropertyDescription("Day Maximum Screen Air Temperature. Unit: Celsius")
                Float dayMaxScreenTemperature,
                @JsonPropertyDescription("Night Minimum Screen Air Temperature. Unit: Celsius")
                Float nightMinScreenTemperature,
                @JsonPropertyDescription("Upper Bound on Day Maximum Screen Air Temperature. Unit: Celsius")
                Float dayUpperBoundMaxTemp,
                @JsonPropertyDescription("Upper Bound on Night Minimum Screen Air Temperature. Unit: Celsius")
                Float nightUpperBoundMinTemp,
                @JsonPropertyDescription("Lower Bound on Day Maximum Screen Air Temperature. Unit: Celsius")
                Float dayLowerBoundMaxTemp,
                @JsonPropertyDescription("Lower Bound on Night Minimum Screen Air Temperature. Unit: Celsius")
                Float nightLowerBoundMinTemp,
                @JsonPropertyDescription("Day Maximum Feels Like Air Temperature. Unit: Celsius")
                Float dayMaxFeelsLikeTemp,
                @JsonPropertyDescription("Night Minimum Feels Like Air Temperature. Unit: Celsius")
                Float nightMinFeelsLikeTemp,
                @JsonPropertyDescription("Upper Bound on Day Maximum Feels Like Air Temperature. Unit: Celsius")
                Float dayUpperBoundMaxFeelsLikeTemp,
                @JsonPropertyDescription("Upper Bound on Night Minimum Feels Like Air Temperature. Unit: Celsius")
                Float nightUpperBoundMinFeelsLikeTemp,
                @JsonPropertyDescription("Lower Bound on Day Maximum Feels Like Air Temperature. Unit: Celsius")
                Float dayLowerBoundMaxFeelsLikeTemp,
                @JsonPropertyDescription("Lower Bound on Night Minimum Feels Like Air Temperature. Unit: Celsius")
                Float nightLowerBoundMinFeelsLikeTemp,
                @JsonPropertyDescription("Probability of Precipitation During The Day. Unit: Percentage")
                Integer dayProbabilityOfPrecipitation,
                @JsonPropertyDescription("Probability of Precipitation During The Night. Unit: Percentage")
                Integer nightProbabilityOfPrecipitation,
                @JsonPropertyDescription("Probability of Snow During The Day. Unit: Percentage")
                Integer dayProbabilityOfSnow,
                @JsonPropertyDescription("Probability of Snow During The Night. Unit: Percentage")
                Integer nightProbabilityOfSnow,
                @JsonPropertyDescription("Probability of Heavy Snow During The Day. Unit: Percentage")
                Integer dayProbabilityOfHeavySnow,
                @JsonPropertyDescription("Probability of Heavy Snow During The Night. Unit: Percentage")
                Integer nightProbabilityOfHeavySnow,
                @JsonPropertyDescription("Probability of Rain During The Day. Unit: Percentage")
                Integer dayProbabilityOfRain,
                @JsonPropertyDescription("Probability of Rain During The Night. Unit: Percentage")
                Integer nightProbabilityOfRain,
                @JsonPropertyDescription("Probability of Heavy Rain During The Day. Unit: Percentage")
                Integer dayProbabilityOfHeavyRain,
                @JsonPropertyDescription("Probability of Heavy Rain During The Night. Unit: Percentage")
                Integer nightProbabilityOfHeavyRain,
                @JsonPropertyDescription("Probability of Hail During The Day. Unit: Percentage")
                Integer dayProbabilityOfHail,
                @JsonPropertyDescription("Probability of Hail During The Night. Unit: Percentage")
                Integer nightProbabilityOfHail,
                @JsonPropertyDescription("Probability of Sferics During The Day. Unit: Percentage")
                Integer dayProbabilityOfSferics,
                @JsonPropertyDescription("Probability of Sferics During The Night. Unit: Percentage")
                Integer nightProbabilityOfSferics
        ) {
        }
    }
}
