package wtf.nucker.skycordhubcore.commands;

import co.aikar.commands.BaseCommand;
import co.aikar.commands.annotation.CommandAlias;
import co.aikar.commands.annotation.CommandPermission;
import co.aikar.commands.annotation.Default;
import co.aikar.commands.annotation.Description;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import wtf.nucker.skycordhubcore.HubCore;
import wtf.nucker.skycordhubcore.configs.Language;

/**
 * @author Nucker
 * @project SkyCordHubCore
 * @date 22/09/2021
 */
@CommandAlias("setjoinlocation|setspawn")
@CommandPermission("hubcore.setjoinlocation")
@Description("sets the join location")
public class SetJoinLocationCommand extends BaseCommand {

    @Default
    public void execute(Player player) {
        HubCore.getInstance().getConfiguration().setJoinLocation(player.getLocation());
        player.sendMessage(Language.JOIN_LOC_SET.getAsString());
    }
}
