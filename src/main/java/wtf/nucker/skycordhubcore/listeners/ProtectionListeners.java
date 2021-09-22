package wtf.nucker.skycordhubcore.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockExplodeEvent;
import org.bukkit.event.entity.*;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.weather.WeatherChangeEvent;
import wtf.nucker.skycordhubcore.HubCore;
import wtf.nucker.skycordhubcore.configs.Config;

/**
 * @author Nucker
 * @project SkyCordHubCore
 * @date 22/09/2021
 */
public class ProtectionListeners implements Listener {

    private final Config config;

    public ProtectionListeners() {
        this.config = HubCore.getInstance().getConfiguration();
    }

    @EventHandler
    public void handleDamage(EntityDamageEvent event) {
        event.setCancelled(config.isProtected("entity-damage"));
    }

    @EventHandler
    public void handleBlockBreak(BlockBreakEvent event) {
        event.setCancelled(config.isProtected("break-blocks"));
    }

    @EventHandler
    public void handleExplosions(BlockExplodeEvent event) {
        event.setCancelled(config.isProtected("explosions"));
    }

    @EventHandler
    public void handleExplosions(EntityExplodeEvent event) {
        event.setCancelled(config.isProtected("explosions"));
    }

    @EventHandler
    public void handleExplosions(FireworkExplodeEvent event) {
        event.setCancelled(config.isProtected("explosions"));
    }

    @EventHandler
    public void handleItemDrop(PlayerDropItemEvent event) {
        event.setCancelled(config.isProtected("item-drop"));
    }

    @EventHandler
    public void handleItemPickup(PlayerPickupItemEvent event) {
        event.setCancelled(config.isProtected("item-pickup"));
    }

    @EventHandler
    public void handleMonsterSpawn(CreatureSpawnEvent event) {
        event.setCancelled(config.isProtected("monster-spawn"));
    }

    @EventHandler
    public void handleChatUse(AsyncPlayerChatEvent event) {
        event.setCancelled(config.isProtected("chat-use"));
    }

    @EventHandler
    public void handleWeatherChange(WeatherChangeEvent event) {
        event.setCancelled(config.isProtected("weather-change"));
    }

    @EventHandler
    public void handleHungry(FoodLevelChangeEvent event) {
        event.setCancelled(config.isProtected("hungry"));
    }
}
