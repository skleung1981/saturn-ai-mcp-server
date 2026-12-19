package net.myskl.ai.mcp.server.dto;

import net.myskl.ai.mcp.server.dto.location.Location;
import net.myskl.ai.mcp.server.dto.location.Locations;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.util.Map;

public class LocationsTest {

    private final JsonMapper mapper = JsonMapper.builder().build();

    @Test
    void testParser() {
        Map<String, Location> locationMap = mapper.readValue(LOCATIONS_DATA, new TypeReference<Map<String, Location>>() {});
        Locations locations = new Locations(locationMap);
        Assertions.assertEquals(12, locations.locations().size());
    }

    private final String LOCATIONS_DATA = """
            {
              "London": {
                "latitude": 51.5074,
                "longitude": -0.1278
              },
              "Birmingham": {
                "latitude": 52.4862,
                "longitude": -1.8904
              },
              "Manchester": {
                "latitude": 53.4808,
                "longitude": -2.2426
              },
              "Leeds": {
                "latitude": 53.8008,
                "longitude": -1.5491
              },
              "Glasgow": {
                "latitude": 55.8642,
                "longitude": -4.2518
              },
              "Edinburgh": {
                "latitude": 55.9533,
                "longitude": -3.1883
              },
              "Liverpool": {
                "latitude": 53.4084,
                "longitude": -2.9916
              },
              "Bristol": {
                "latitude": 51.4545,
                "longitude": -2.5879
              },
              "Sheffield": {
                "latitude": 53.3811,
                "longitude": -1.4701
              },
              "Cardiff": {
                "latitude": 51.4816,
                "longitude": -3.1791
              },
              "Belfast": {
                "latitude": 54.5973,
                "longitude": -5.9301
              },
              "Newcastle": {
                "latitude": 54.9783,
                "longitude": -1.6178
              }
            }
            """;

}
