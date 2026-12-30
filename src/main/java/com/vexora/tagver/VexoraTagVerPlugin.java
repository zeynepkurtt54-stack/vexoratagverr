package com.vexora.tagver;

import org.bukkit.plugin.java.JavaPlugin;

import java.util.List;

public class VexoraTagVerPlugin extends JavaPlugin {

    public static final List<String> TAGS = List.of(
            "Kurucu",
            "Yönetici",
            "manager",
            "developer",
            "Baş.asistan",
            "asistan",
            "sr.aac",
            "aac",
            "sr.rehber",
            "rehber",
            "medya+",
            "medya",
            "Mvip",
            "Cvip",
            "vip"
    );

    private TagVerCommand tagVerCommand;

    @Override
    public void onEnable() {
        this.tagVerCommand = new TagVerCommand(this);
        if (getCommand("tagmenu") != null) {
            getCommand("tagmenu").setExecutor(tagVerCommand);
        }
        getServer().getPluginManager().registerEvents(new TagVerListener(this), this);
    }

    public TagVerCommand getTagVerCommand() {
        return tagVerCommand;
    }
}
