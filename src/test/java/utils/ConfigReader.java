package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("config.properties dosyası classpath içerisinde bulunamadı.");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("config.properties yüklenirken hata oluştu.", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }

    public static int getInt(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            throw new RuntimeException("Key bulunamadı: " + key);
        }
        return Integer.parseInt(value);
    }
}