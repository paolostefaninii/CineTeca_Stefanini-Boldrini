package util;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Config {

    private static final Properties properties = new Properties();

    private Config(){}

    static {
        try (InputStream in = new FileInputStream("config/config.properties")) {
            properties.load(in);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String get(String chiave) {
        return properties.getProperty(chiave);
    }
}