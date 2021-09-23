package wtf.nucker.skycordhubcore;

import co.aikar.commands.BukkitCommandManager;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;
import wtf.nucker.skycordhubcore.commands.SetJoinLocationCommand;
import wtf.nucker.skycordhubcore.configs.ArmorConfig;
import wtf.nucker.skycordhubcore.configs.Config;
import wtf.nucker.skycordhubcore.configs.Language;
import wtf.nucker.skycordhubcore.listeners.DoubleJumpListeners;
import wtf.nucker.skycordhubcore.listeners.PlayerListener;
import wtf.nucker.skycordhubcore.listeners.ProtectionListeners;
import wtf.nucker.skycordhubcore.managers.ScoreboardManager;
import wtf.nucker.skycordhubcore.utils.menuUtils.MenuManager;

public final class HubCore extends JavaPlugin {

    private static HubCore instance;

    private BukkitCommandManager cmdManager;
    private ScoreboardManager scoreboardManager;
    private MenuManager menuManager;

    private Config config;
    private ArmorConfig armorConfig;

    @Override
    public void onEnable() {
        // Plugin startup logic
        instance = this;

        if(Bukkit.getPluginManager().getPlugin("PlaceholderAPI") == null) {
            System.out.println("No placeholder api install. Plugin disabling");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }

        this.config = new Config(this);
        this.armorConfig = new ArmorConfig();
        Language.setup();

        this.cmdManager = new BukkitCommandManager(this);
        this.registerCommands(this.cmdManager);
        this.registerEvents(this.getServer().getPluginManager());

        this.scoreboardManager = new ScoreboardManager();
        this.menuManager = new MenuManager(this);

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    private void registerCommands(BukkitCommandManager manager) {
        manager.registerCommand(new SetJoinLocationCommand());
    }

    private void registerEvents(PluginManager manager) {
        manager.registerEvents(new PlayerListener(), this);
        manager.registerEvents(new DoubleJumpListeners(), this);
        manager.registerEvents(new ProtectionListeners(), this);
    }


    public static HubCore getInstance() {
        return instance;
    }

    public Config getConfiguration() {
        return this.config;
    }

    public ScoreboardManager getScoreboardManager() {
        return scoreboardManager;
    }

    public BukkitCommandManager getCmdManager() {
        return this.cmdManager;
    }

    public MenuManager getMenuManager() {
        return menuManager;
    }

    public ArmorConfig getArmorConfig() {
        return armorConfig;
    }
}
