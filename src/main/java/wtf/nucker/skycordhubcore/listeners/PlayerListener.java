package wtf.nucker.skycordhubcore.listeners;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import wtf.nucker.skycordhubcore.HubCore;
import wtf.nucker.skycordhubcore.configs.Config;
import wtf.nucker.skycordhubcore.configs.Language;
import wtf.nucker.skycordhubcore.managers.ScoreboardManager;
import wtf.nucker.skycordhubcore.utils.menuUtils.builders.MenuBuilder;

import java.util.List;

/**
 * @author Nucker
 * @project SkyCordHubCore
 * @date 22/09/2021
 */
public class PlayerListener implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        // Clear inventory
        event.getPlayer().getInventory().clear();

        // Join location
        Config config = HubCore.getInstance().getConfiguration();
        if(config.isJoinLocationEnabled()) {
            event.getPlayer().teleport(config.getJoinLocation());
        }

        // Join message
        List<String> joinMessage = Language.JOIN_MESSAGE.getAsList();
        event.getPlayer().sendMessage(joinMessage.toArray(new String[0]));

        // Scoreboard
        ScoreboardManager manager = HubCore.getInstance().getScoreboardManager();
        manager.createBoard(event.getPlayer());
        manager.updateBoard(event.getPlayer());

        // Add compass
        ItemStack compass =  new ItemStack(Material.COMPASS);
        event.getPlayer().getInventory().setItem(config.getCompassSlot(), compass);

        // Give sandstone
        event.getPlayer().getInventory().addItem(new ItemStack(Material.SANDSTONE, 64));

        // Armor
        HubCore.getInstance().getArmorConfig().loadArmor(event.getPlayer());
    }

    @EventHandler
    public void onBlockPlace(BlockPlaceEvent event) {
        Config config = HubCore.getInstance().getConfiguration();
        Location blockLoc = event.getBlock().getLocation();

        if(blockLoc.getBlockX() == config.getJoinLocation().getBlockX() && blockLoc.getBlockX() == config.getJoinLocation().getBlockX()) {
            System.out.println("yes");
            event.setCancelled(true);
            return;
        }

        if(!event.getBlock().getType().equals(Material.SANDSTONE)) {
            event.setCancelled(true);
            return;
        }
        if (event.getPlayer().getItemInHand().getType().equals(Material.SANDSTONE)) {
            event.getPlayer().getItemInHand().setAmount(64);
        }


        Bukkit.getScheduler().runTaskLater(HubCore.getInstance(), () -> event.getBlock().setType(Material.AIR), 5 * 20 /* 5 seconds in ticks */);
    }

    @EventHandler
    public void onItemInteract(PlayerInteractEvent event) {
        if(!event.getAction().name().contains("RIGHT")) return;
        if(event.getItem() == null || event.getItem().getType() != Material.COMPASS) return;

        MenuBuilder.buildCompassMenu(event.getPlayer());
    }
}
