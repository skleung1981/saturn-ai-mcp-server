package net.myskl.ai.mcp.server.dto.weather.threehourly;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ThreeHourlyWeatherDto(String type, List<ThreeHourlyWeatherFeature> features) {

    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record ThreeHourlyWeatherFeature(String type, ThreeHourlyWeatherFeatureProperties properties) {

        @JsonInclude(JsonInclude.Include.NON_NULL)
        public record ThreeHourlyWeatherFeatureProperties(List<ThreeHourlyWeatherTimeSeries> timeSeries) {
        }

        @JsonInclude(JsonInclude.Include.NON_NULL)
        public record ThreeHourlyWeatherTimeSeries(
                @JsonPropertyDescription("Forecast time. Format: ISO 8601")
                String time,
                @JsonPropertyDescription("Maximum Screen Air Temperature Over Previous Three Hours. Unit: Celsius")
                Float maxScreenAirTemp,
                @JsonPropertyDescription("Minimum Screen Air Temperature Over Previous Three Hours. Unit: Celsius")
                Float minScreenAirTemp,
                @JsonPropertyDescription("Maximum 10m Wind Gust Speed Over Previous Three Hours. Unit: Metres per second")
                Float max10mWindGust,
                @JsonPropertyDescription("Three Hour Significant Weather Code")
                Integer significantWeatherCode,
                @JsonPropertyDescription("Total Precipitation Amount Over Previous Three Hours. Unit: Millimetres")
                Float totalPrecipAmount,
                @JsonPropertyDescription("Total Snow Amount Over Previous Three Hours. Unit: Millimetres")
                Float totalSnowAmount,
                @JsonPropertyDescription("10m Wind Speed Over Previous Three Hours. Unit: Metres per second")
                Float windSpeed10m,
                @JsonPropertyDescription("10m Wind From Direction Over Previous Three Hours. Unit: Degrees")
                Integer windDirectionFrom10m,
                @JsonPropertyDescription("10m Wind Gust Speed Over Previous Three Hours. Unit: Metres per second")
                Float windGustSpeed10m,
                @JsonPropertyDescription("Visibility Over Previous Three Hours. Unit: Metres")
                Integer visibility,
                @JsonPropertyDescription("Mean Sea Level Pressure Over Previous Three Hours. Unit: Pascals")
                Integer mslp,
                @JsonPropertyDescription("Screen Relative Humidity Over Previous Three Hours. Unit: Percentage")
                Float screenRelativeHumidity,
                @JsonPropertyDescription("Feels Like Temperature Over Previous Three Hours. Unit: Celsius")
                Float feelsLikeTemp,
                @JsonPropertyDescription("Maximum UV Index Over Previous Three Hours")
                Integer uvIndex,
                @JsonPropertyDescription("Three Hour Probability of Precipitation. Unit: Percentage")
                Integer probOfPrecipitation,
                @JsonPropertyDescription("Three Hour Probability of Snow. Unit: Percentage")
                Integer probOfSnow,
                @JsonPropertyDescription("Three Hour Probability of Heavy Snow. Unit: Percentage")
                Integer probOfHeavySnow,
                @JsonPropertyDescription("Three Hour Probability of Rain. Unit: Percentage")
                Integer probOfRain,
                @JsonPropertyDescription("Three Hour Probability of Heavy Rain. Unit: Percentage")
                Integer probOfHeavyRain,
                @JsonPropertyDescription("Three Hour Probability of Hail. Unit: Percentage")
                Integer probOfHail,
                @JsonPropertyDescription("Three Hour Probability of Sferics. Unit: Percentage")
                Integer probOfSferics) {
        }
    }
}
