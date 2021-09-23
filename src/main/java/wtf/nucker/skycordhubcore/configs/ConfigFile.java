package wtf.nucker.skycordhubcore.configs;

import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;
import wtf.nucker.skycordhubcore.HubCore;

import java.io.File;
import java.io.IOException;

/**
 * @author Nucker
 * @project SkyCordHubCore
 * @date 22/09/2021
 * Class for creating custom config files
 */
public class ConfigFile {

    private final File file;
    private final YamlConfiguration yaml;

    /**
     * Generate and load custom yaml file
     * @param name Name of config file
     */
    public ConfigFile(String name) {
        if(!name.endsWith(".yml")) name = name+".yml";
        Plugin plugin = HubCore.getInstance();
        File dir = plugin.getDataFolder();
        if(!dir.exists()) {
            dir.mkdirs();
        }
        file = new File(dir, name);

        if(!file.exists()) {
            plugin.saveResource(name, false);
        }

        yaml = new YamlConfiguration();

        try {
            yaml.load(file);
        }catch (IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }
    }

    /**
     * Saves config file
     */
    public void save() {
        try {
            yaml.save(file);
        }catch (IOException e) {
            e.printStackTrace();
        }
    }

    protected File getFile() {
        return this.file;
    }

    public YamlConfiguration getConfig() {
        return this.yaml;
    }
}
