package utils;

import datamodel.UserTestData;
import org.yaml.snakeyaml.LoaderOptions;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.InputStream;

/**
 * Utility class to load configuration data from YAML files.
 */
public class ConfigLoader {
    public static UserTestData loadTestData() {
        Yaml yaml = new Yaml(new Constructor(UserTestData.class, new LoaderOptions()));
        String filePath = "testdata/testdata.yml";
        InputStream inputStream = ConfigLoader.class.getClassLoader().getResourceAsStream(filePath);
        if (inputStream == null) {
            throw new RuntimeException("CRITICAL: Test data file not found at " + filePath);
        }
        return yaml.load(inputStream);
    }
}
