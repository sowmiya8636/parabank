package com.parabank.utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties props = new Properties();

    static {

        try {

            FileInputStream fis =
                    new FileInputStream("src/test/resources/config.properties");

            props.load(fis);

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    public static String getBrowser() {
        return props.getProperty("browser");
    }

    public static String getBaseUrl() {
        return props.getProperty("baseUrl");
    }

    public static String getUsername() {
        return props.getProperty("username");
    }

    public static String getPassword() {
        return props.getProperty("password");
    }

    public static int getTimeout() {
        return Integer.parseInt(props.getProperty("timeout"));
    }
}