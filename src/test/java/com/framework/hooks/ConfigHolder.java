package com.framework.hooks;

import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@SuppressWarnings({"unchecked", "rawtypes"})
public class ConfigHolder {

    private static final ConfigHolder INSTANCE = new ConfigHolder();
    private final Map<String, Object> config;

    private ConfigHolder() {
        Yaml yaml = new Yaml();
        InputStream inputStream = ConfigHolder.class.getClassLoader().getResourceAsStream("config.yaml");
        if (inputStream == null) {
            throw new RuntimeException("No se encontró el archivo config.yaml en src/test/resources/");
        }
        this.config = yaml.load(inputStream);
    }

    public static ConfigHolder get() {
        return INSTANCE;
    }

    public String getRunEnvironmentUrl(String appName) {
        String targetEnv = System.getProperty("environment", "INT");
        List environments = (List) config.get("environments");

        for (Object item : environments) {
            Map<String, Object> env = (Map<String, Object>) item;
            if (targetEnv.equalsIgnoreCase((String) env.get("name"))) {
                Map<String, String> urls = (Map<String, String>) env.get("urls");
                return urls.get(appName);
            }
        }
        throw new RuntimeException("No se encontró el entorno '" + targetEnv + "' en config.yaml");
    }

    public Map<String, Object> getActiveDevice() {
        String targetDevice = System.getProperty("device", "");
        List devices = (List) config.get("devices");

        for (Object item : devices) {
            Map<String, Object> device = (Map<String, Object>) item;
            String name = (String) device.get("name");
            boolean isDefault = Boolean.TRUE.equals(device.get("default"));

            if (!targetDevice.isEmpty() && targetDevice.equalsIgnoreCase(name)) {
                return device;
            }
            if (targetDevice.isEmpty() && isDefault) {
                return device;
            }
        }
        throw new RuntimeException("No se encontró ningún device activo o por defecto en config.yaml");
    }

    public String getBrowserType() {
        return ((String) getActiveDevice().get("type")).toLowerCase();
    }

    public List<String> getArguments() {
        Object args = getActiveDevice().get("arguments");
        return args != null ? (List<String>) args : Collections.emptyList();
    }

    public int getTimeoutMillis(String key, int defaultMillis) {
        Map<String, Object> timeouts = (Map<String, Object>) getActiveDevice().get("timeouts");
        if (timeouts != null && timeouts.containsKey(key)) {
            return ((Number) timeouts.get(key)).intValue();
        }
        return defaultMillis;
    }

    public int getTimeoutSeconds(String key, int defaultSeconds) {
        return getTimeoutMillis(key, defaultSeconds * 1000) / 1000;
    }
}