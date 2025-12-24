package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Utility class to read properties from a configuration file.
 */
public class PropReader {

    public static String getProperty(String key) {
        Properties properties = new Properties();
        try {
            String filepath = "config.properties";
            InputStream fileInputStream = PropReader.class.getClassLoader().getResourceAsStream(filepath);
            properties.load(fileInputStream);
            String value = properties.getProperty(key);
            if (value == null || value.trim().isEmpty()) {
                throw new RuntimeException("No Value found for key: " + key);
            }
            return value;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
