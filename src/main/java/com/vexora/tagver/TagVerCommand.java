package com.vexora.tagver;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.ArrayList;
import java.util.List;

public class TagVerCommand implements CommandExecutor {

    private final VexoraTagVerPlugin plugin;

    public TagVerCommand(VexoraTagVerPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player viewer)) {
            sender.sendMessage("Bu komut sadece oyuncular icindir.");
            return true;
        }
        openPlayerMenu(viewer);
        return true;
    }

    public void openPlayerMenu(Player viewer) {
        List<Player> online = new ArrayList<>(Bukkit.getOnlinePlayers());
        int size = Math.min(54, Math.max(9, ((online.size() + 8) / 9) * 9));
        Inventory inv = Bukkit.createInventory(null, size, Component.text("Tag Menusu - Oyuncu Sec"));

        int slot = 0;
        for (Player target : online) {
            if (slot >= size) break;
            ItemStack head = new ItemStack(Material.PLAYER_HEAD);
            SkullMeta meta = (SkullMeta) head.getItemMeta();
            meta.setOwningPlayer(target);
            meta.displayName(Component.text("§e" + target.getName()));
            meta.lore(List.of(Component.text("§7Tag vermek icin tikla")));
            head.setItemMeta(meta);
            inv.setItem(slot++, head);
        }

        viewer.openInventory(inv);
    }

    public void openTagMenu(Player viewer, Player target) {
        Inventory inv = Bukkit.createInventory(null, 27, Component.text("Tag Sec: " + target.getName()));
        int[] slots = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14};

        for (int i = 0; i < VexoraTagVerPlugin.TAGS.size(); i++) {
            String tag = VexoraTagVerPlugin.TAGS.get(i);
            ItemStack tagItem = new ItemStack(Material.NAME_TAG);
            var meta = tagItem.getItemMeta();
            meta.displayName(Component.text("§b" + tag));
            meta.lore(List.of(
                    Component.text("§7Hedef: §f" + target.getName()),
                    Component.text("§aTiklayarak bu tagi ver")
            ));
            tagItem.setItemMeta(meta);
            inv.setItem(slots[i], tagItem);
        }

        ItemStack clear = new ItemStack(Material.BARRIER);
        var clearMeta = clear.getItemMeta();
        clearMeta.displayName(Component.text("§cTagi Kaldir"));
        clear.setItemMeta(clearMeta);
        inv.setItem(22, clear);

        ItemStack back = new ItemStack(Material.ARROW);
        var backMeta = back.getItemMeta();
        backMeta.displayName(Component.text("§eGeri Don"));
        back.setItemMeta(backMeta);
        inv.setItem(26, back);

        viewer.openInventory(inv);
    }
}
