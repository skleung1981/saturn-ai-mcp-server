package net.myskl.ai.mcp.server.util;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class TestFixtures {

    public static String readResource(String resourcePath) {
        try (var in = TestFixtures.class.getResourceAsStream(resourcePath)) {
            Objects.requireNonNull(in, () -> "Missing test resource: " + resourcePath);
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to read test resource: " + resourcePath, e);
        }
    }
}
