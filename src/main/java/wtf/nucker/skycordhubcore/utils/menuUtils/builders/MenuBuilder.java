package wtf.nucker.skycordhubcore.utils.menuUtils.builders;

import net.minecraft.server.v1_8_R3.ItemStack;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import wtf.nucker.skycordhubcore.HubCore;
import wtf.nucker.skycordhubcore.configs.Config;
import wtf.nucker.skycordhubcore.utils.menuUtils.Menu;

/**
 * @author Nucker
 * @project SkyCordHubCore
 * @date 22/09/2021
 */
public class MenuBuilder {

    public static Menu buildCompassMenu(Player player) {
        Config config = HubCore.getInstance().getConfiguration();
        Menu menu = new Menu(config.getCompassMenuRows(), config.getCompassMenuTitle());

        config.getCompassMenuItems().forEach(button ->  menu.setButton(button, button.getSlot()));

        menu.fillMenu();
        menu.open(player);
        return menu;
    }
}
