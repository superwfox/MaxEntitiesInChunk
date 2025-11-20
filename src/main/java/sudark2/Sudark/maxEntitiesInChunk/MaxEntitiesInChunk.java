package sudark2.Sudark.maxEntitiesInChunk;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import sudark2.Sudark.maxEntitiesInChunk.Command.CommandManager;
import sudark2.Sudark.maxEntitiesInChunk.Command.TabManager;

import static sudark2.Sudark.maxEntitiesInChunk.FileManager.loadConfig;

public final class MaxEntitiesInChunk extends JavaPlugin {

    @Override
    public void onEnable() {
        loadConfig();
        Bukkit.getPluginManager().registerEvents(new EntitySpawnListener(), this);

        getCommand("LimitEntitiesInChunk").setExecutor(new CommandManager());
        getCommand("LimitEntitiesInChunk").setTabCompleter(new TabManager());
    }

    static Plugin get(){
        return Bukkit.getPluginManager().getPlugin("MaxEntitiesInChunk");
    }
}
