package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    // Reads a value from configuration.properties (key=value)
    public static String readProperty(String key) {
        Properties properties = new Properties();
        try {
            properties.load(new FileInputStream("configuration.properties"));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return properties.getProperty(key);
    }
}
