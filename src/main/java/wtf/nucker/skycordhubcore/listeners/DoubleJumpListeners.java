package wtf.nucker.skycordhubcore.listeners;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerGameModeChangeEvent;
import org.bukkit.event.player.PlayerToggleFlightEvent;
import wtf.nucker.skycordhubcore.HubCore;
import xyz.xenondevs.particle.ParticleBuilder;
import xyz.xenondevs.particle.ParticleEffect;

import java.util.HashSet;
import java.util.Set;

/**
 * @author Nucker
 * @project SkyCordHubCore
 * @date 22/09/2021
 */
public class DoubleJumpListeners implements Listener {

    /**
     * Schedule task to check fly cache etc
     */
    public DoubleJumpListeners() {
        Bukkit.getScheduler().scheduleSyncRepeatingTask(HubCore.getInstance(), () -> {
            for (Player player : Bukkit.getOnlinePlayers()) {
                if (player.getGameMode() == GameMode.CREATIVE || player.getAllowFlight()) {
                    continue;
                }

                if (onBlock(player) && !player.getAllowFlight()) {
                    player.setAllowFlight(true);
                    player.setFlying(false);
                    doubleJump.remove(player.getName());
                }
            }
        }, 0L, 1L);
    }

    private final Set<String> doubleJump = new HashSet<>();
    static Set<String> flyCache = new HashSet<>();

    @EventHandler
    public void onDoubleJump(PlayerToggleFlightEvent event) {
        Player player = event.getPlayer();
        if (player.getGameMode().equals(GameMode.CREATIVE)) return;
        if (player.isFlying()) return;
        if (flyCache.contains(player.getName())) return;

        event.setCancelled(true);
        player.setFlying(false);
        player.setAllowFlight(false);
        doubleJump.add(player.getName());
        player.setVelocity(player.getLocation().getDirection().multiply(
                1.5
        ).setY(0.8));
        player.playSound(player.getLocation(), Sound.EXPLODE, 1f, 1f);
        //player.playEffect(player.getLocation().add(0, -1, 0), Effect.ENDER_SIGNAL, 1f);
        new ParticleBuilder(ParticleEffect.EXPLOSION_NORMAL, player.getLocation()).setAmount(100).display(Bukkit.getOnlinePlayers());
    }

    @EventHandler
    public void gamemodeChange(PlayerGameModeChangeEvent event) {
        doubleJump.remove(event.getPlayer().getName());
        flyCache.remove(event.getPlayer().getName());
    }

    private static boolean onBlock(Player player) {
        double xMod = player.getLocation().getX() % 1.0D;
        if (player.getLocation().getX() < 0.0D) {
            ++xMod;
        }
        double zMod = player.getLocation().getZ() % 1.0D;
        if (player.getLocation().getZ() < 0.0D) {
            ++zMod;
        }
        int xMin = 0;
        int xMax = 0;
        int zMin = 0;
        int zMax = 0;
        if (xMod < 0.3D) {
            xMin = -1;
        }
        if (xMod > 0.7D) {
            xMax = 1;
        }
        if (zMod < 0.3D) {
            zMin = -1;
        }
        if (zMod > 0.7D) {
            zMax = 1;
        }
        for (int x = xMin; x <= xMax; ++x) {
            for (int z = zMin; z <= zMax; ++z) {
                if (player.getLocation().add((double) x, -0.5D, (double) z).getBlock().getType() != Material.AIR && !player.getLocation().add((double) x, -0.5D, (double) z).getBlock().isLiquid()) {
                    return true;
                }
            }
        }
        return false;
    }
}
