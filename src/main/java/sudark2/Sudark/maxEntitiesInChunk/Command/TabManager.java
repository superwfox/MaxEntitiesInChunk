package sudark2.Sudark.maxEntitiesInChunk.Command;

import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class TabManager implements TabCompleter {
    @Override
    public @Nullable List<String> onTabComplete(@NotNull CommandSender commandSender, @NotNull Command command, @NotNull String s, @NotNull String[] strings) {
        if (strings.length == 1) {
            return List.of("set", "cancel","list");
        }

        if (strings.length == 2 && strings[0].equalsIgnoreCase("set")) {
            return List.of("<数量：整数>");
        }

        return List.of();
    }
}
