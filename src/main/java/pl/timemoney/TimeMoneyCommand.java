package pl.timemoney;


import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;



public class TimeMoneyCommand implements CommandExecutor {


    private final TimeMoney plugin;



    public TimeMoneyCommand(TimeMoney plugin) {

        this.plugin = plugin;

    }



    @Override
    public boolean onCommand(
            CommandSender sender,
            Command command,
            String label,
            String[] args) {



        if (!sender.hasPermission(
                "timemoney.admin")) {


            sender.sendMessage(
                    ChatColor.RED +
                    "Brak permisji!");

            return true;
        }



        if (args.length == 1 &&
                args[0].equalsIgnoreCase(
                        "reload")) {


            plugin.reloadConfig();



            sender.sendMessage(
                    ChatColor.translateAlternateColorCodes(
                            '&',
                            plugin.getConfig()
                            .getString(
                            "messages.reload")));


            return true;

        }



        sender.sendMessage(
                ChatColor.YELLOW +
                "/timemoney reload");


        return true;

    }

}
