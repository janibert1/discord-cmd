package nl.jdries.discordcmd;

import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class DiscordCmd extends JavaPlugin implements CommandExecutor {

    private static final MiniMessage MM = MiniMessage.miniMessage();

    private static final String MSG =
        "<gray>💬 Join us on Discord: <aqua><click:open_url:'https://discord.gg/zPZBPbQgx'>" +
        "<underlined>discord.gg/zPZBPbQgx</underlined></click></aqua></gray>";

    @Override
    public void onEnable() {
        getCommand("discord").setExecutor(this);
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        sender.sendMessage(MM.deserialize(MSG));
        return true;
    }
}
