// 🎯 ملف الكود الأساسي للبلوجن
// يحتوي على منطق البلوجن — هنا يمكنك تغيير الرسالة التي تظهر عند موت اللاعب

package com.marawan.mysticdeath;

import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;

public class MysticDeath extends JavaPlugin implements Listener {

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getLogger().info("✅ MysticDeath Enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("❌ MysticDeath Disabled!");
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        String playerName = event.getEntity().getName();
        // ✏️ يمكنك تعديل الرسالة هنا لتخصيص ما يظهر عند موت اللاعب
        Bukkit.broadcastMessage("💀 اللاعب " + playerName + " مات!");
    }
}
