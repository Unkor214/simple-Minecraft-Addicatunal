package me.unkor.simpleMinecraftAddicatunal.events;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import org.bukkit.*;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEvent;

public class GrowBark implements Listener {
    @EventHandler(ignoreCancelled = false, priority = EventPriority.NORMAL)
    public void GrowABark(PlayerInteractEvent event) {
        //if player not cliked on stripped block use a bone meal
        if (event.getAction().isRightClick() &&
                !Tag.LOGS.isTagged(event.getClickedBlock().getType()) &&
                        event.getPlayer().getItemInHand().getType() != Material.BONE_MEAL)
            return;
        if (!event.getClickedBlock().getType().toString().startsWith("STRIPPED_")) return;

        //get log material and set this to cliked block data
        event.getClickedBlock().setType(Material.valueOf(event.getClickedBlock().getType().toString().replaceAll(
                "^STRIPPED_", "")));

        //spawn composter particle
        Particle.COMPOSTER.builder()
                .location(event.getClickedBlock().getLocation().toCenterLocation())
                .offset(0.5, 0.5, 0.5)
                .count(10)
                .receivers(16, true)
                .spawn();
        //play bone meal sounds to player
        event.getPlayer().playSound(Sound.sound(Key.key("item.bone_meal_use"), Sound.Source.PLAYER,
                1f, 1f));

        //if player in creative, and you can use bone meal unlimited
        if (event.getPlayer().getGameMode() == GameMode.CREATIVE) return;
        event.getPlayer().getItemInHand().setAmount(event.getPlayer().getItemInHand().getAmount() -1);

        //i don't like my work. I'm so tired -_.
    }
}
