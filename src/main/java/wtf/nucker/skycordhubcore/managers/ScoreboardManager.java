package wtf.nucker.skycordhubcore.managers;

import fr.mrmicky.fastboard.FastBoard;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import wtf.nucker.skycordhubcore.HubCore;
import wtf.nucker.skycordhubcore.utils.ChatUtils;

import java.util.HashMap;

/**
 * @author Nucker
 * @project KitPvpCore
 * @date 01/07/2021
 */
public class ScoreboardManager {

    private final HashMap<Player, FastBoard> boards;

    /**
     * Creates currently open boards map and schedules task to update all of the players boards every 5 seconds
     */
    public ScoreboardManager() {
        boards = new HashMap<>();
        Bukkit.getScheduler().runTaskTimer(HubCore.getInstance(), () -> {
            if (Bukkit.getServer().getOnlinePlayers().size() > 0) {
                Bukkit.getServer().getOnlinePlayers().forEach(this::updateBoard);
            }
        }, 0L, 5 * 20);
    }

    /**
     * Creates a board if a player dosent already have one.
     * This is handled when they join and can be ignored
     * @param player The player the board is being created for
     * @return instance of said board
     */
    public FastBoard createBoard(Player player) {
        ConfigurationSection section = HubCore.getInstance().getConfig().getConfigurationSection("scoreboard");
        return buildBoard(player, section);
    }

    /**
     * Simple util method to build a board
     * @param player The player having the board being built
     * @param section Section where the board is being loaded from
     * @return instance of said board
     */
    private FastBoard buildBoard(Player player, ConfigurationSection section) {
        FastBoard board = new FastBoard(player);
        board.updateTitle(ChatUtils.translate(section.getString("title")));

        for (int i = 0; i < section.getStringList("board").size(); i++) {
            board.updateLine(i, PlaceholderAPI.setPlaceholders(player, ChatUtils.translate(section.getStringList("board").get(i))));
        }
        this.getBoards().put(player, board);
        return board;
    }

    /**
     * method to update the board of a player
     * @param player the player who is being updated
     */
    public void updateBoard(Player player) {
        FastBoard board = this.getBoardByPlayer(player);
        for (int i = 0; i < HubCore.getInstance().getConfig().getStringList("scoreboard.lines").size(); i++) {
            board.updateLine(i, PlaceholderAPI.setPlaceholders(player, ChatUtils.translate(HubCore.getInstance().getConfig().getStringList("scoreboard.lines").get(i))));
        }
    }

    public void clearBoard(Player player) {
        this.createBoard(player).delete();
    }

    private HashMap<Player, FastBoard> getBoards() {
        return boards;
    }

    public FastBoard getBoardByPlayer(Player player) {
        if(!this.getBoards().containsKey(player)) {
            return null;
        }

        return this.getBoards().get(player);
    }
}
