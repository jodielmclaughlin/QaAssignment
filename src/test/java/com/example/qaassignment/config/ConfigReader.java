package com.example.qaassignment.config;

import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.nio.file.Path;
import java.util.Map;


public class ConfigReader {

    private static final Map<String, Object> CONFIG = loadConfiguration();


    private static Map<String, Object> loadConfiguration() {

        String environment =
                System.getProperty("env", "local");

        String configFile =
                "config/application-"
                        + environment
                        + ".yml";

        InputStream inputStream =
                ConfigReader.class
                        .getClassLoader()
                        .getResourceAsStream(configFile);

        if (inputStream == null) {
            throw new IllegalStateException(
                    "Configuration file not found: "
                            + configFile
            );
        }

        Yaml yaml = new Yaml();

        return yaml.load(inputStream);
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> section(
            String name
    ) {
        return (Map<String, Object>) CONFIG.get(name);
    }


    public static String baseUrl() {
        return section("api")
                .get("base-url")
                .toString();
    }

    public static String processPath() {
        return section("api")
                .get("process-path")
                .toString();
    }

    public static Path inputFolder() {
        return Path.of(
                section("folders")
                        .get("input")
                        .toString()
        );
    }

    public static Path processedFolder() {
        return Path.of(
                section("folders")
                        .get("processed")
                        .toString()
        );
    }

    public static Path encodedFolder() {
        return Path.of(
                section("folders")
                        .get("encoded")
                        .toString()
        );
    }

    public static Path errorFolder() {
        return Path.of(
                section("folders")
                        .get("error")
                        .toString()
        );
    }
}