package constants;

import utils.LogConfig;

public class KeyValue {
    public static String USER_NAME = LogConfig.getValue("environments.default.base.username");
    public static String PASSWORD = LogConfig.getValue("environments.default.base.password");
    public static String VIEW_SYSTEM_URL = LogConfig.getValue("environments.default.viewSystemUser.url");
}
