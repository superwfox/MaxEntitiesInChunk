package sudark2.Sudark.maxEntitiesInChunk;

import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntitySpawnEvent;

import static sudark2.Sudark.maxEntitiesInChunk.FileManager.ChunksInWorld;

public class EntitySpawnListener implements Listener {

    @EventHandler(ignoreCancelled = true)
    public void onEntitySpawn(EntitySpawnEvent event) {

        if (event.getEntity() instanceof LivingEntity) {

            Location location = event.getLocation();
            Chunk chunk = location.getChunk();
            int chunkX = chunk.getX();
            int chunkZ = chunk.getZ();

            String chunkCode = chunkX + "," + chunkZ;
            String worldName = location.getWorld().getName();
            int count = chunk.getEntities().length;

            int limit = 20;
            if (ChunksInWorld.containsKey(chunk.getWorld().getName())) {
                if (ChunksInWorld.get(worldName).containsKey(chunkCode))
                    limit = ChunksInWorld.get(worldName).get(chunkCode);
            }

            if (count > limit) {
                event.setCancelled(true);
            }

        }

    }
}
