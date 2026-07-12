package pl.timemoney;

import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public class TimeMoney extends JavaPlugin {

    private static TimeMoney instance;
    private Economy economy;

    @Override
    public void onEnable() {

        instance = this;

        saveDefaultConfig();

        if (!setupEconomy()) {
            getLogger().severe("Nie znaleziono Vault Economy!");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }

        getLogger().info("TimeMoney wlaczony!");

        new MoneyTask(this).start();

        getCommand("timemoney")
                .setExecutor(new TimeMoneyCommand(this));
    }


    private boolean setupEconomy() {

        if (Bukkit.getPluginManager()
                .getPlugin("Vault") == null) {

            return false;
        }


        RegisteredServiceProvider<Economy> rsp =
                Bukkit.getServicesManager()
                        .getRegistration(Economy.class);


        if (rsp == null) {
            return false;
        }


        economy = rsp.getProvider();

        return economy != null;
    }


    public Economy getEconomy() {
        return economy;
    }


    public static TimeMoney getInstance() {
        return instance;
    }
}
