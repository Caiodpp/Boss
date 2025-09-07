package br.com.caiotest2;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Zombie;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public final class Main extends JavaPlugin {

    @Override
    public void onEnable() {

        List<String> defaultMessages = new ArrayList<>();
        defaultMessages.add("Bem vindos");
        defaultMessages.add("tchau");
        String texto = defaultMessages.get(1);
        Bukkit.broadcastMessage (texto);
        AtomicInteger time = new AtomicInteger(5);
        Bukkit.getScheduler().runTaskTimer(this, () -> {
            if (time.get() > 0) {  // Só executa se for MAIOR que 0
                String text = "§F§LAnúncio: §F§LO §4§Lboss §F§Lirá spawnar em "+ time.get() +" minutos";
                Bukkit.broadcastMessage(text);

                time.set(time.get() - 1);
            } else if (time.get() == 0) {
                // Quando time for exatamente 0, mostra mensagem final
                Bukkit.broadcastMessage("§F§LAnúncio: §4§LBoss spawnado!");

                World world = Bukkit.getWorld("world");
                Location spawnLocation = new Location(world, -241, 71, -170);
                Zombie zombieboss = (Zombie) world.spawnEntity(spawnLocation, EntityType.ZOMBIE);

                zombieboss.setCustomName("§5§LBoss Zombie");
                zombieboss.setCustomNameVisible(true);

                time.set(time.get() - 1); // Define como -1 para não repetir

            }

        }, 0L, 10L * 20L);
        // Plugin startup logic

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
