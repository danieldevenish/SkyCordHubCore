package wtf.nucker.skycordhubcore.configs;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;
import wtf.nucker.skycordhubcore.utils.ItemBuilder;
import wtf.nucker.skycordhubcore.utils.menuUtils.Button;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Nucker
 * @project SkyCordHubCore
 * @date 22/09/2021
 */
public class Config {

    private final FileConfiguration config;
    private final Plugin plugin;

    /**
     * Saves default config file
     * @param plugin the plugin with the config file
     */
    public Config(Plugin plugin) {
        plugin.saveDefaultConfig();
        this.config = plugin.getConfig();
        this.plugin = plugin;
    }

    public boolean isJoinLocationEnabled() {
        return this.config.getBoolean("join-location.enabled");
    }

    public Location getJoinLocation() {
        World world = Bukkit.getWorld(config.getString("join-location.location.world"));
        int x = config.getInt("join-location.location.x");
        int y = config.getInt("join-location.location.y");
        int z = config.getInt("join-location.location.z");
        float yaw = config.getInt("join-location.location.yaw");
        float pitch = config.getInt("join-location.location.pitch");

        return new Location(world, x, y, z, yaw, pitch);
    }

    public void setJoinLocation(Location location) {
        config.set("join-location.location.x", (int) location.getX());
        config.set("join-location.location.y", (int) location.getY());
        config.set("join-location.location.z", (int) location.getZ());
        config.set("join-location.location.yaw", (int) location.getYaw());
        config.set("join-location.location.pitch", (int) location.getPitch());
        this.save();
    }

    public int getCompassSlot() {
        return config.getInt("compass-slot");
    }

    public String getCompassMenuTitle() {
        return config.getString("compass-menu.title");
    }

    public int getCompassMenuRows() {
        return config.getInt("compass-menu.rows");
    }

    public List<Button> getCompassMenuItems() {
        List<Button> items = new ArrayList<>();
        for (String key : config.getConfigurationSection("compass-menu.items").getKeys(false)) {
            ConfigurationSection section = config.getConfigurationSection("compass-menu.items." + key);
            ItemBuilder builder = new ItemBuilder();
            if(section.contains("material")) builder.setType(Material.valueOf(section.getString("material")));
            if(section.contains("name")) builder.setName(config.getString("name"));
            if(section.contains("durability")) builder.setData((short) config.getInt("durability"));
            if(section.contains("amount")) builder.setAmount(config.getInt("amount"));
            if(section.contains("lore")) builder.setLore(config.getStringList("lore"));
            Button button = new Button(builder.build()) {
                @Override
                public void onClick(InventoryClickEvent event) {
                    if(event.getWhoClicked() instanceof Player) {
                        Player player = (Player) event.getWhoClicked();
                        player.performCommand(section.getString("command.execute"));
                    }
                }
            };
            button.setSlot(section.getInt("slot"));
            items.add(button);
        }

        return items;
    }

    public boolean isProtected(String protectionPath) {
        return this.config.getBoolean("protection." + protectionPath);
    }

    public void reload() {
        plugin.reloadConfig();
    }

    public void save() {
        plugin.saveConfig();
    }
}
