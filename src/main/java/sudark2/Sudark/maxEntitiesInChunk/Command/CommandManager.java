package sudark2.Sudark.maxEntitiesInChunk.Command;

import org.bukkit.Chunk;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import sudark2.Sudark.maxEntitiesInChunk.FileManager;

import java.util.HashMap;

import static sudark2.Sudark.maxEntitiesInChunk.FileManager.ChunksInWorld;

public class CommandManager implements CommandExecutor {

    @Override
    public boolean onCommand(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {

        if (commandSender instanceof Player pl) {

            Chunk chunk = pl.getLocation().getChunk();

            int chunkX = chunk.getX();
            int chunkZ = chunk.getZ();
            String chunkCode = chunkX + "," + chunkZ;
            String worldName = chunk.getWorld().getName();

            if (args.length == 1) {
                if (args[0].equalsIgnoreCase("cancel")) {
                    if (ChunksInWorld.containsKey(worldName)) cancelChunk(pl, worldName, chunkCode);
                    else pl.sendMessage("[§eLimitEntitiesInChunk§r] \n        区块[§e" + chunkCode + "§r]没有设置上限");
                    return true;
                }

                if (args[0].equalsIgnoreCase("list")) {
                    for (String nameOfWorld : ChunksInWorld.keySet()) {
                        pl.sendMessage("[§eLimitEntitiesInChunk§r] \n   世界[§e" + nameOfWorld + "§r]的区块上限列表：");
                        for (String chunkKey : ChunksInWorld.get(nameOfWorld).keySet()) {
                            pl.sendMessage("\n      区块[§e" + chunkKey + "§r]的上限为 §b" + ChunksInWorld.get(nameOfWorld).get(chunkKey));
                        }
                    }
                    return true;
                }
            }

            if (args.length == 2 && args[0].equalsIgnoreCase("set")) {
                int amount;

                try {
                    amount = Integer.parseInt(args[1]);
                } catch (Exception e) {
                    pl.sendMessage("[§eLimitEntitiesInChunk§r] \n        请输入一个有效的整数");
                    return false;
                }

                if (ChunksInWorld.containsKey(worldName)) {
                    ChunksInWorld.get(worldName).put(chunkCode, amount);
                } else {
                    ChunksInWorld.put(worldName, new HashMap<>());
                    ChunksInWorld.get(worldName).put(chunkCode, amount);
                }
                pl.sendMessage("[§eLimitEntitiesInChunk§r] \n        区块[§e" + chunkCode + "§r]已设置上限 §b" + amount);
                FileManager.saveData();
                return true;
            }
        }


        return false;
    }

    private void cancelChunk(Player pl, String worldName, String chunkCode) {
        ChunksInWorld.get(worldName).remove(chunkCode);
        pl.sendMessage("[§eLimitEntitiesInChunk§r] \n        区块[§e" + chunkCode + "§r]已恢复默认上限 §b20");
        FileManager.saveData();
    }
}
