package pl.timemoney;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;


public class MoneyTask {


    private final TimeMoney plugin;


    public MoneyTask(TimeMoney plugin) {
        this.plugin = plugin;
    }


    public void start() {


        int minutes =
                plugin.getConfig()
                .getInt("reward.interval-minutes");


        long ticks =
                minutes * 60L * 20L;



        new BukkitRunnable() {


            @Override
            public void run() {


                for (Player player :
                        Bukkit.getOnlinePlayers()) {


                    if (plugin.getConfig()
                            .getBoolean(
                            "settings.disable-afk-reward")) {


                        if (isAFK(player)) {
                            continue;
                        }

                    }



                    double money =
                            plugin.getConfig()
                            .getDouble(
                            "reward.amount");



                    money *= getMultiplier(player);



                    plugin.getEconomy()
                            .depositPlayer(
                            player,
                            money);



                    String message =
                            plugin.getConfig()
                            .getString(
                            "messages.paid")
                            .replace(
                            "%money%",
                            String.valueOf(money));



                    player.sendMessage(
                            ChatColor.translateAlternateColorCodes(
                            '&',
                            message));

                }

            }


        }.runTaskTimer(
                plugin,
                ticks,
                ticks);

    }



    private boolean isAFK(Player player) {

        /*
        Prosty system.
        Jeśli masz EssentialsX,
        można później podpiąć prawdziwe AFK.
        */

        return false;
    }



    private double getMultiplier(Player player) {


        double multiplier = 1.0;



        if (player.hasPermission(
                "timemoney.multiplier.vip")) {


            multiplier =
                    plugin.getConfig()
                    .getDouble(
                    "multipliers.vip.multiplier");

        }


        return multiplier;
    }

}
