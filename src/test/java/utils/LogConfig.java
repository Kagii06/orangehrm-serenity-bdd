package utils;

import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

public class LogConfig {
    static EnvironmentVariables env = SystemEnvironmentVariables.createEnvironmentVariables();

    public static String getValue(String value) {
        return EnvironmentSpecificConfiguration.from(env).getProperty(value);
    }
}
