package com.vexora.tagver;

import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

public class TagVerListener implements Listener {

    private final VexoraTagVerPlugin plugin;

    public TagVerListener(VexoraTagVerPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player viewer)) return;

        String title = PlainTextComponentSerializer.plainText().serialize(event.getView().title());
        ItemStack current = event.getCurrentItem();
        if (current == null || current.getType() == Material.AIR) return;

        TagVerCommand menu = plugin.getTagVerCommand();

        if (title.equals("Tag Menusu - Oyuncu Sec")) {
            event.setCancelled(true);
            if (current.getType() == Material.PLAYER_HEAD && current.getItemMeta() instanceof SkullMeta meta) {
                if (meta.getOwningPlayer() != null) {
                    Player target = Bukkit.getPlayer(meta.getOwningPlayer().getUniqueId());
                    if (target != null) {
                        menu.openTagMenu(viewer, target);
                    }
                }
            }
            return;
        }

        if (title.startsWith("Tag Sec: ")) {
            event.setCancelled(true);
            String targetName = title.substring("Tag Sec: ".length()).trim();
            Player target = Bukkit.getPlayerExact(targetName);
            if (target == null) {
                viewer.sendMessage("§cOyuncu sunucuda degil.");
                viewer.closeInventory();
                return;
            }

            if (current.getType() == Material.ARROW) {
                menu.openPlayerMenu(viewer);
                return;
            }

            if (current.getType() == Material.BARRIER) {
                Bukkit.dispatchCommand(
                        Bukkit.getConsoleSender(),
                        "lp user " + target.getName() + " meta clear prefix"
                );
                viewer.sendMessage("§e" + target.getName() + " oyuncusunun tagi kaldirildi.");
                viewer.closeInventory();
                return;
            }

            if (current.getType() == Material.NAME_TAG && current.hasItemMeta() && current.getItemMeta().hasDisplayName()) {
                String tag = PlainTextComponentSerializer.plainText().serialize(current.getItemMeta().displayName());
                Bukkit.dispatchCommand(
                        Bukkit.getConsoleSender(),
                        "lp user " + target.getName() + " meta setprefix 100 \"&7[" + tag + "&7] \""
                );
                viewer.sendMessage("§a" + target.getName() + " oyuncusuna §e" + tag + " §atagi verildi.");
                viewer.closeInventory();
            }
        }
    }
}
