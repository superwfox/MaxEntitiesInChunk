package sudark2.Sudark.maxEntitiesInChunk;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static sudark2.Sudark.maxEntitiesInChunk.MaxEntitiesInChunk.get;

public class FileManager {
    static File folder = get().getDataFolder();
    static File configFile = new File(folder, "chunks.yml");

    public static Map<String, Map<String, Integer>> ChunksInWorld = new HashMap<>();
    static YamlConfiguration config = YamlConfiguration.loadConfiguration(configFile);

    public static void loadConfig() {
        if (!folder.exists()) folder.mkdir();

        if (!configFile.exists()) {
            try {
                configFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        loadData();
    }

    static void loadData() {
        for (String worldName : config.getKeys(false)) {

            Map<String, Integer> chunkMap = new HashMap<>();
            ConfigurationSection worldSection = config.getConfigurationSection(worldName);

            for (String chunkKey : worldSection.getKeys(false)) {
                int value = worldSection.getInt(chunkKey);
                chunkMap.put(chunkKey, value);
            }

            ChunksInWorld.put(worldName, chunkMap);
        }
    }

    public static void saveData() {

        for (Map.Entry<String, Map<String, Integer>> worldEntry : ChunksInWorld.entrySet()) {
            String worldName = worldEntry.getKey();
            Map<String, Integer> chunkMap = worldEntry.getValue();

            for (Map.Entry<String, Integer> chunkEntry : chunkMap.entrySet()) {
                String chunkKey = chunkEntry.getKey();
                Integer value = chunkEntry.getValue();

                config.set(worldName + "." + chunkKey, value);
            }
        }

        try {
            config.save(configFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
