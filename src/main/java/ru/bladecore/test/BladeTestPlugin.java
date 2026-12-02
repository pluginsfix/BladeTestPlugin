package ru.bladecore.test;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;
import ru.bladecore.BladeCoreAPI;

public class BladeTestPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        if (!BladeCoreAPI.verifyPlugin(this)) {
            return;
        }
        getLogger().info("Лицензия подтверждена! BladeTestPlugin успешно запущен.");
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (command.getName().equalsIgnoreCase("bladetest")) {
            sender.sendMessage(ChatColor.GREEN + "[BladeTestPlugin] Лицензия активна, плагин работает!");
            return true;
        }
        return false;
    }
}
