package net.myskl.ai.mcp.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan(basePackages = "net.myskl.ai.mcp.server")
@ConfigurationPropertiesScan
@EnableCaching
@SpringBootApplication
public class SaturnAiMcpServer {

    static void main(String[] args) {
        SpringApplication.run(SaturnAiMcpServer.class, args);
    }
}
