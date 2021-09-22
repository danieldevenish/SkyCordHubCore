package wtf.nucker.skycordhubcore.utils.menuUtils;

import net.minecraft.server.v1_8_R3.ItemStack;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.plugin.Plugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * @author Nucker
 * @project KitPvpCore
 * @date 01/07/2021
 */
public class MenuManager {

    private final Map<UUID, Button> buttons;
    private final Map<Player, Menu> openMenus;

    public MenuManager(Plugin plugin) {
        this.buttons = new HashMap<>();
        this.openMenus = new HashMap<>();
        plugin.getServer().getPluginManager().registerEvents(this.getListener(), plugin);
    }

    public Listener getListener() {
        return new Listener() {

            @EventHandler
            public void onClick(InventoryClickEvent e) {
                if (e.getCurrentItem() == null || e.getCurrentItem().getType().equals(Material.AIR)) return;
                openMenus.forEach(((player, menu) -> {
                    if (e.getWhoClicked() == player && e.getInventory().equals(menu.getInventory())) {
                        menu.listeners.forEach(event -> event.accept(e));
                        e.setCancelled(menu.canceledClicks);
                    }
                }));
                if (Button.isButton(e.getCurrentItem())) {
                    e.setCancelled(true);
                    ItemStack craftItem = CraftItemStack.asNMSCopy(e.getCurrentItem());
                    if(craftItem.getTag() != null) {
                        Button.getButtonById(UUID.fromString(craftItem.getTag().getString("button").replace("\"", ""))).onClick(e);
                    }
                }
            }

            @EventHandler
            public void onClose(InventoryCloseEvent e) {
                if (e.getPlayer() instanceof Player) {
                    Player player = (Player) e.getPlayer();
                    openMenus.forEach(((p, menu) -> {
                        if (p == player && e.getInventory().equals(menu.getInventory())) {
                            menu.closeEvent.accept(e);
                        }
                    }));
                    openMenus.remove(player);
                }
            }
        };
    }

    public void registerButton(Button button) {
        this.buttons.put(button.getId(), button);
    }

    public Map<UUID, Button> getButtons() {
        return buttons;
    }

    public Map<Player, Menu> getOpenMenus() {
        return openMenus;
    }
}
