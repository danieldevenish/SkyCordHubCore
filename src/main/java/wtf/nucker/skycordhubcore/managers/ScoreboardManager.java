package wtf.nucker.skycordhubcore.managers;

import fr.mrmicky.fastboard.FastBoard;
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

    public ScoreboardManager() {
        boards = new HashMap<>();
        Bukkit.getScheduler().runTaskTimer(HubCore.getInstance(), () -> {
            if (Bukkit.getServer().getOnlinePlayers().size() > 0) {
                Bukkit.getServer().getOnlinePlayers().forEach(this::updateBoard);
            }
        }, 0L, 5 * 20);
    }

    public FastBoard createBoard(Player player) {
        ConfigurationSection section = HubCore.getInstance().getConfig().getConfigurationSection("scoreboard");
        return buildBoard(player, section);
    }

    private FastBoard buildBoard(Player player, ConfigurationSection section) {
        FastBoard board = new FastBoard(player);
        board.updateTitle(ChatUtils.translate(section.getString("title")));

        for (int i = 0; i < section.getStringList("board").size(); i++) {
            board.updateLine(i, ChatUtils.translate(section.getStringList("board").get(i)));
        }
        this.getBoards().put(player, board);
        return board;
    }

    public void updateBoard(Player player) {
        FastBoard board = this.getBoardByPlayer(player);
        for (int i = 0; i < HubCore.getInstance().getConfig().getStringList("scoreboard.lines").size(); i++) {
            board.updateLine(i, ChatUtils.translate(HubCore.getInstance().getConfig().getStringList("scoreboard.lines").get(i)));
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
