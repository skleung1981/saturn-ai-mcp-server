package net.myskl.ai.mcp.server.dto.weather;

public enum ForecastPeriod {

    HOURLY("hourly"),
    THREE_HOURLY("three-hourly"),
    DAILY("daily");

    private final String value;

    ForecastPeriod(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
