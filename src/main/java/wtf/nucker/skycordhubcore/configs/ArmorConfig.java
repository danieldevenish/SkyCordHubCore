package wtf.nucker.skycordhubcore.configs;

import org.bukkit.Color;
import org.bukkit.DyeColor;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Nucker
 * @project SkyCordHubCore
 * @date 22/09/2021
 */
public class ArmorConfig extends ConfigFile {

    public ArmorConfig() {
        super("armor.yml");
    }

    public void loadArmor(Player player) {
        for (ConfigurationSection armorSection : this.getArmorSections()) {
            if(player.hasPermission(armorSection.getString("permission"))) {
                ItemStack chestplate = this.getArmorPiece(this.getColorFromString(armorSection.getString("color")), "CHESTPLATE");
                ItemStack leggings = this.getArmorPiece(this.getColorFromString(armorSection.getString("color")), "LEGGINGS");
                ItemStack boots = this.getArmorPiece(this.getColorFromString(armorSection.getString("color")), "BOOTS");

                ItemStack helmet = new ItemStack(Material.STAINED_GLASS);

                player.getInventory().setHelmet(helmet);
                player.getInventory().setChestplate(chestplate);
                player.getInventory().setLeggings(leggings);
                player.getInventory().setBoots(boots);
                return;
            }
        }
    }

    public List<ConfigurationSection> getArmorSections() {
        List<ConfigurationSection> res = new ArrayList<>();
        for (String key : this.getConfig().getConfigurationSection("armors").getKeys(false)) {
            res.add(this.getConfig().getConfigurationSection("armors." + key));
        }

        return res;
    }

    private ItemStack getArmorPiece(Color color, String type) {
        ItemStack item = new ItemStack(Material.valueOf("LEATHER_" + type));
        LeatherArmorMeta meta = (LeatherArmorMeta) item.getItemMeta();
        meta.setColor(color);
        item.setItemMeta(meta);

        return item;
    }


    private Color getColorFromString(String value) {
        switch (value.toUpperCase()) {
            case "WHITE":
                return Color.WHITE;
            case "SILVER":
                return Color.SILVER;
            case "GRAY":
                return Color.GRAY;
            case "RED":
                return Color.RED;
            case "MAROON":
                return Color.MAROON;
            case "YELLOW":
                return Color.YELLOW;
            case "OLIVE":
                return Color.OLIVE;
            case "LIME":
                return Color.LIME;
            case "GREEN":
                return Color.GREEN;
            case "AQUA":
                return Color.AQUA;
            case "TEAL":
                return Color.TEAL;
            case "BLUE":
                return Color.BLUE;
            case "NAVY":
                return Color.NAVY;
            case "FUCHSIA":
                return Color.FUCHSIA;
            case "PURPLE":
                return Color.PURPLE;
            case "ORANGE":
                return Color.ORANGE;
            default:
                return Color.BLACK;
        }
    }
}
