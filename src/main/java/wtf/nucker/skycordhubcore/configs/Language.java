package wtf.nucker.skycordhubcore.configs;

import wtf.nucker.skycordhubcore.utils.ChatUtils;

import java.util.List;

/**
 * @author Nucker
 * @project SkyCordHubCore
 * @date 22/09/2021
 * Enum to access all messages from the config
 */
public enum Language {

    JOIN_MESSAGE("join-message"),
    JOIN_LOC_SET("join-location-set");

    private static ConfigFile configFile;

    private final String path;

    Language(String path) {
        this.path = path;
    }


    public String getAsString() {
        return ChatUtils.translate(configFile.getConfig().getString(this.path));
    }

    public List<String> getAsList() {
        return ChatUtils.translate(configFile.getConfig().getStringList(this.path));
    }


    /**
     * Sets up the config file. Is ran on the onEnable
     */
    public static void setup() {
        configFile = new ConfigFile("messages.yml");
    }

    public static ConfigFile getConfigFile() {
        return configFile;
    }
}
